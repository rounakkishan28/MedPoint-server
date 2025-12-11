package com.example.medpoint.MedPoint.services;

import com.example.medpoint.MedPoint.dtos.auth.*;
import com.example.medpoint.MedPoint.entities.User;
import com.example.medpoint.MedPoint.exceptions.ResourceNotFoundException;
import com.example.medpoint.MedPoint.exceptions.UnauthorizedException;
import com.example.medpoint.MedPoint.repositories.UserRepository;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class AuthService {

    @Value("${spring.profiles.active:dev}")
    private String activeProfile;

    @Value("${jwt.accessTokenExpiration:600000}")
    private Long accessTokenExpiration;

    @Value("${jwt.refreshTokenExpiration:15552000000}")
    private Long refreshTokenExpiration;

    private PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final NotificationService notificationService;

    private void addCookie(HttpServletResponse response, String key, String value, Long age) {
        Cookie cookie = new Cookie(key, value);
        cookie.setHttpOnly(true);
        cookie.setSecure("prod".equals(activeProfile));
        cookie.setPath("/");
        cookie.setMaxAge((int) (age / 1000));
        response.addCookie(cookie);
    }

    private void clearCookie(HttpServletResponse response, String key) {
        Cookie cookie = new Cookie(key, null);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setPath("/");
        cookie.setMaxAge(0);
        response.addCookie(cookie);
    }

    public LoginResponseDto loginUser(LoginRequestDto loginRequestDto, HttpServletResponse response) {
        User user = userRepository.findByEmail(loginRequestDto.getEmail());
        if (!passwordEncoder.matches(loginRequestDto.getPassword(), user.getPassword())) {
            log.info("Invalid credentials");
            throw new UnauthorizedException("Invalid credentials");
        }
        String accessToken = jwtService.generateAccessToken(user.getId(), user.getEmail());
        String refreshToken = jwtService.generateRefreshToken(user.getId());
        user.setRefreshToken(refreshToken);
        userRepository.save(user);
        addCookie(response, "medpointAccessToken", accessToken, accessTokenExpiration);
        addCookie(response, "medpointRefreshToken", refreshToken, refreshTokenExpiration);
        return LoginResponseDto.builder()
                .userId(user.getId())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public LoginResponseDto refreshToken(HttpServletRequest request, HttpServletResponse response) {
        String refreshToken = null;
        if(request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if (cookie.getName().equals("medpointRefreshToken")) {
                    refreshToken = cookie.getValue();
                }
            }
        }
        if (refreshToken == null || !jwtService.validateToken(refreshToken)) {
            throw new UnauthorizedException("Invalid refresh token");
        }
        Long userId = jwtService.extractUserId(refreshToken);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (!refreshToken.equals(user.getRefreshToken())) {
            throw new UnauthorizedException("Invalid refresh token");
        }
        String newAccessToken = jwtService.generateAccessToken(user.getId(), user.getEmail());
        addCookie(response, "medpointAccessToken", newAccessToken, accessTokenExpiration);
        return LoginResponseDto.builder()
                .userId(userId)
                .accessToken(newAccessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public void logoutUser(Long id, HttpServletResponse response) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
        user.setRefreshToken(null);
        userRepository.save(user);
        clearCookie(response, "medpointAccessToken");
        clearCookie(response, "medpointRefreshToken");
    }

    public void changePassword(Long id, ChangePasswordRequestDto changePasswordRequestDto, HttpServletResponse response) throws BadRequestException {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
        if (!passwordEncoder.matches(changePasswordRequestDto.getOldPassword(), user.getPassword())) {
            throw new UnauthorizedException("Invalid old password");
        }
        if (!changePasswordRequestDto.getNewPassword().equals(changePasswordRequestDto.getConfirmPassword())) {
            throw new UnauthorizedException("New password and confirm password do not match");
        }
        if (passwordEncoder.matches(changePasswordRequestDto.getNewPassword(), user.getPassword())) {
            throw new BadRequestException("New password must be different from old password");
        }
        user.setPassword(passwordEncoder.encode(changePasswordRequestDto.getNewPassword()));
        user.setRefreshToken(null);
        userRepository.save(user);
        clearCookie(response, "medpointAccessToken");
        clearCookie(response, "medpointRefreshToken");
        notificationService.sendPasswordChangeNotification(user.getEmail());
    }

    public void forgotPassword(ForgotPasswordRequestDto forgotPasswordRequestDto) {
        User user = userRepository.findByEmail(forgotPasswordRequestDto.getEmail());
        if (user == null) {
            // for security reasons, don't reveal that email doesn't exist
            return;
        }
        String resetToken = UUID.randomUUID().toString();
        user.setResetPasswordToken(resetToken);
        user.setResetPasswordTokenExpiry(LocalDateTime.now().plusMinutes(15));
        userRepository.save(user);
        notificationService.sendPasswordResetNotification(user.getEmail(), resetToken);
    }

    public void resetPassword(ResetPasswordRequestDto resetPasswordRequestDto) throws BadRequestException {
        User user = userRepository.findByResetPasswordToken(resetPasswordRequestDto.getToken());
        if (user == null || user.getResetPasswordTokenExpiry().isBefore(LocalDateTime.now())) {
            throw new UnauthorizedException("Invalid reset token");
        }
        if (!resetPasswordRequestDto.getNewPassword().equals(resetPasswordRequestDto.getConfirmPassword())) {
            throw new BadRequestException("Passwords don't match");
        }
        user.setResetPasswordToken(null);
        user.setResetPasswordTokenExpiry(null);
        user.setRefreshToken(null);
        userRepository.save(user);
    }
}
