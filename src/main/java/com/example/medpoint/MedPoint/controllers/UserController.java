package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.advices.ApiResponse;
import com.example.medpoint.MedPoint.dtos.auth.*;
import com.example.medpoint.MedPoint.dtos.user.*;
import com.example.medpoint.MedPoint.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(path = "/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping(path = "/register")
    public ResponseEntity<ApiResponse<UserResponseDto>> registerUser(@Valid @RequestBody UserRegistrationDto userRegistrationDto) {
        UserResponseDto userResponseDto = userService.registerUser(userRegistrationDto);
        ApiResponse<UserResponseDto> apiResponse = new ApiResponse<>(true, "User registered successfully", userResponseDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<ApiResponse<UserResponseDto>> getUserById(@PathVariable Long id) {
        UserResponseDto userResponseDto = userService.getUserById(id);
        ApiResponse<UserResponseDto> apiResponse = new ApiResponse<>(true, "User Successfully Found", userResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @PatchMapping(path = "/{id}")
    public ResponseEntity<ApiResponse<UserResponseDto>> updateUser(@PathVariable Long id, @Valid @RequestBody UserUpdateDto userUpdateDto) {
        UserResponseDto userResponseDto = userService.updateUser(id, userUpdateDto);
        ApiResponse<UserResponseDto> apiResponse = new ApiResponse<>(true, "User Successfully Updated", userResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @PatchMapping(path = "/avatar/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<UserResponseDto>> updateAvatar(@PathVariable Long id, @RequestParam("avatar") MultipartFile avatar) {
        UserResponseDto userResponseDto = userService.updateAvatar(id, avatar);
        ApiResponse<UserResponseDto> apiResponse = new ApiResponse<>(true, "User Avatar Successfully Updated", userResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
}
