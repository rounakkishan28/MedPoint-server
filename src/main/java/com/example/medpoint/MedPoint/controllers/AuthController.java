package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.advices.ApiResponse;
import com.example.medpoint.MedPoint.dtos.auth.*;
import com.example.medpoint.MedPoint.services.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final AuthService authService;

    @PostMapping(path = "/login")
    public ResponseEntity<ApiResponse<LoginResponseDto>> login(@Valid @RequestBody LoginRequestDto loginRequestDto, HttpServletResponse response) {
        LoginResponseDto loginResponseDto = authService.loginUser(loginRequestDto, response);
        ApiResponse<LoginResponseDto> apiResponse = new ApiResponse<>(true, "Login successfully", loginResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @PostMapping(path = "/logout")
    public ResponseEntity<ApiResponse<Void>> logout(HttpServletRequest request, HttpServletResponse response) {
        Long userId = (Long) request.getAttribute("userId");
        authService.logoutUser(userId, response);
        ApiResponse<Void> apiResponse = new ApiResponse<>(true, "Logout successfully", null);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<ApiResponse<LoginResponseDto>> refreshAccessToken(HttpServletRequest request, HttpServletResponse response) {
        LoginResponseDto loginResponseDto = authService.refreshToken(request, response);
        ApiResponse<LoginResponseDto> apiResponse = new ApiResponse<>(true, "Refresh token successfully", loginResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @PostMapping("/change-password")
    public ResponseEntity<ApiResponse<Void>> changePassword(@Valid @RequestBody ChangePasswordRequestDto changePasswordRequestDto, HttpServletRequest request, HttpServletResponse response) throws BadRequestException {
        Long userId = (Long) request.getAttribute("userId");
        authService.changePassword(userId, changePasswordRequestDto, response);
        ApiResponse<Void> apiResponse = new ApiResponse<>(true, "Password changed successfully. Please login again.", null);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<ApiResponse<Void>> forgotPassword(@RequestBody @Valid ForgotPasswordRequestDto forgotPasswordRequestDto) {
        authService.forgotPassword(forgotPasswordRequestDto);
        ApiResponse<Void> apiResponse = new ApiResponse<>(true, "If this email exists, a reset link has been sent", null);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<ApiResponse<Void>> resetPassword(@RequestBody @Valid ResetPasswordRequestDto resetPasswordRequestDto) throws BadRequestException {
        authService.resetPassword(resetPasswordRequestDto);
        ApiResponse<Void> apiResponse = new ApiResponse<>(true, "Password reset successfully", null);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
}
