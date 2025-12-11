package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.advices.ApiResponse;
import com.example.medpoint.MedPoint.dtos.user.UserRegistrationDto;
import com.example.medpoint.MedPoint.dtos.user.UserResponseDto;
import com.example.medpoint.MedPoint.dtos.user.UserUpdateDto;
import com.example.medpoint.MedPoint.entities.enums.BloodGroup;
import com.example.medpoint.MedPoint.entities.enums.Gender;
import com.example.medpoint.MedPoint.entities.enums.UserStatus;
import com.example.medpoint.MedPoint.services.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockMultipartFile;

import java.time.LocalDate;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void registerUser_ShouldReturnCreatedUser() {
        UserRegistrationDto registrationDto = UserRegistrationDto.builder()
                .email("test@example.com")
                .fullName("John Doe")
                .password("password123")
                .phoneNumber("1234567890")
                .dateOfBirth(LocalDate.of(1990, 1, 1))
                .gender(Gender.MALE)
                .bloodGroup(BloodGroup.A_POSITIVE)
                .emergencyContactName("Jane Doe")
                .emergencyContactPhone("0987654321")
                .build();

        UserResponseDto responseDto = UserResponseDto.builder()
                .id(1L)
                .email("test@example.com")
                .fullName("John Doe")
                .userStatus(UserStatus.ACTIVE)
                .build();

        when(userService.registerUser(registrationDto)).thenReturn(responseDto);

        ResponseEntity<ApiResponse<UserResponseDto>> response = userController.registerUser(registrationDto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(true, response.getBody().getSuccess());
        assertEquals("User registered successfully", response.getBody().getMessage());
        assertEquals(responseDto, response.getBody().getData());

        verify(userService, times(1)).registerUser(registrationDto);
    }

    @Test
    void getUserById_ShouldReturnUser() {
        Long userId = 1L;
        UserResponseDto responseDto = UserResponseDto.builder()
                .id(userId)
                .fullName("John Doe")
                .email("test@example.com")
                .userStatus(UserStatus.ACTIVE)
                .build();

        when(userService.getUserById(userId)).thenReturn(responseDto);

        ResponseEntity<ApiResponse<UserResponseDto>> response = userController.getUserById(userId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody().getSuccess());
        assertEquals("User Successfully Found", response.getBody().getMessage());
        assertEquals(responseDto, response.getBody().getData());

        verify(userService, times(1)).getUserById(userId);
    }

    @Test
    void updateUser_ShouldReturnUpdatedUser() {
        Long userId = 1L;
        UserUpdateDto updateDto = UserUpdateDto.builder()
                .fullName("John Updated")
                .phoneNumber("1112223333")
                .allergies(Arrays.asList("Peanuts"))
                .build();

        UserResponseDto responseDto = UserResponseDto.builder()
                .id(userId)
                .fullName("John Updated")
                .email("test@example.com")
                .allergies(Arrays.asList("Peanuts"))
                .userStatus(UserStatus.ACTIVE)
                .build();

        when(userService.updateUser(userId, updateDto)).thenReturn(responseDto);

        ResponseEntity<ApiResponse<UserResponseDto>> response = userController.updateUser(userId, updateDto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody().getSuccess());
        assertEquals("User Successfully Updated", response.getBody().getMessage());
        assertEquals(responseDto, response.getBody().getData());

        verify(userService, times(1)).updateUser(userId, updateDto);
    }

    @Test
    void updateAvatar_ShouldReturnUpdatedUser() throws Exception {
        Long userId = 1L;
        MockMultipartFile avatar = new MockMultipartFile(
                "avatar", "avatar.png", "image/png", "test image content".getBytes()
        );

        UserResponseDto responseDto = UserResponseDto.builder()
                .id(userId)
                .fullName("John Doe")
                .avatarUrl("http://example.com/avatar.png")
                .userStatus(UserStatus.ACTIVE)
                .build();

        when(userService.updateAvatar(userId, avatar)).thenReturn(responseDto);

        ResponseEntity<ApiResponse<UserResponseDto>> response = userController.updateAvatar(userId, avatar);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody().getSuccess());
        assertEquals("User Avatar Successfully Updated", response.getBody().getMessage());
        assertEquals(responseDto, response.getBody().getData());

        verify(userService, times(1)).updateAvatar(userId, avatar);
    }
}
