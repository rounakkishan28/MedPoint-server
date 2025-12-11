package com.example.medpoint.MedPoint.handlers;

import com.example.medpoint.MedPoint.entities.User;
import com.example.medpoint.MedPoint.services.JwtService;
import com.example.medpoint.MedPoint.services.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    @Value("${spring.profiles.active:dev}")
    private String activeProfile;

    @Value("${jwt.accessTokenExpiration:600000}")
    private Long accessTokenExpiration;

    @Value("${jwt.refreshTokenExpiration:15552000000}")
    private Long refreshTokenExpiration;

    private final UserService userService;
    private final JwtService jwtService;

    private void addCookie(HttpServletResponse response, String key, String value, Long age) {
        Cookie cookie = new Cookie(key, value);
        cookie.setHttpOnly(true);
        cookie.setSecure("prod".equals(activeProfile));
        cookie.setPath("/");
        cookie.setMaxAge((int) (age / 1000));
        response.addCookie(cookie);
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        OAuth2AuthenticationToken token = (OAuth2AuthenticationToken) authentication;
        DefaultOAuth2User oAuth2User = (DefaultOAuth2User) token.getPrincipal();
        String email = oAuth2User.getAttribute("email");
        User user = userService.getUserByEmail(email);
        Long id;
        if (user == null) {
            user = User.builder()
                    .fullName(oAuth2User.getAttribute("name"))
                    .email(email)
                    .build();
            id = userService.save(user).getId();
        } else id = user.getId();
        String accessToken = jwtService.generateAccessToken(id, email);
        String refreshToken = jwtService.generateRefreshToken(id);
        user.setRefreshToken(refreshToken);
        userService.save(user);
        addCookie(response, "medpointAccessToken", accessToken, accessTokenExpiration);
        addCookie(response, "medpointRefreshToken", refreshToken, refreshTokenExpiration);
        getRedirectStrategy().sendRedirect(request, response, "/"); // modify url as needed
    }
}
