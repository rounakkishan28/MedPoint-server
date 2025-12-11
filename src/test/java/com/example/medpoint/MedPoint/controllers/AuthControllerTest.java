package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.dtos.auth.*;
import com.example.medpoint.MedPoint.services.AuthService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class AuthControllerTest {

    @Mock
    private AuthService authService;

    @InjectMocks
    private AuthController authController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(authController).build();

        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    // Helper Response DTO
    private LoginResponseDto mockLoginResponse() {
        return LoginResponseDto.builder()
                .accessToken("access123")
                .refreshToken("refresh123")
                .build();
    }


    @Test
    void testLogin() throws Exception {
        LoginRequestDto requestDto = new LoginRequestDto("test@gmail.com", "password123");
        LoginResponseDto responseDto = mockLoginResponse();

        when(authService.loginUser(any(LoginRequestDto.class), any(HttpServletResponse.class)))
                .thenReturn(responseDto);

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.accessToken").value("access123"));
    }


    @Test
    void testLogout() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setAttribute("userId", 10L);

        MockHttpServletResponse response = new MockHttpServletResponse();

        // No return value needed
        doNothing().when(authService).logoutUser(eq(10L), any(HttpServletResponse.class));

        mockMvc.perform(post("/api/v1/auth/logout")
                        .requestAttr("userId", 10L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Logout successfully"));
    }


    @Test
    void testRefreshToken() throws Exception {
        LoginResponseDto responseDto = mockLoginResponse();

        when(authService.refreshToken(any(HttpServletRequest.class), any(HttpServletResponse.class)))
                .thenReturn(responseDto);

        mockMvc.perform(post("/api/v1/auth/refresh-token"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.accessToken").value("access123"))
                .andExpect(jsonPath("$.message").value("Refresh token successfully"));
    }


    @Test
    void testChangePassword() throws Exception {
        ChangePasswordRequestDto requestDto =
                new ChangePasswordRequestDto("oldPass123", "newPass123", "newPass123");

        doNothing().when(authService)
                .changePassword(eq(10L), any(ChangePasswordRequestDto.class), any(HttpServletResponse.class));

        mockMvc.perform(post("/api/v1/auth/change-password")
                        .requestAttr("userId", 10L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message")
                        .value("Password changed successfully. Please login again."));
    }


    @Test
    void testForgotPassword() throws Exception {
        ForgotPasswordRequestDto requestDto = new ForgotPasswordRequestDto("email@test.com");

        doNothing().when(authService).forgotPassword(any(ForgotPasswordRequestDto.class));

        mockMvc.perform(post("/api/v1/auth/forgot-password")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message")
                        .value("If this email exists, a reset link has been sent"));
    }


    @Test
    void testResetPassword() throws Exception {
        ResetPasswordRequestDto requestDto =
                new ResetPasswordRequestDto("token123", "newpass123", "newpass123");

        doNothing().when(authService).resetPassword(any(ResetPasswordRequestDto.class));

        mockMvc.perform(post("/api/v1/auth/reset-password")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message")
                        .value("Password reset successfully"));
    }
}
