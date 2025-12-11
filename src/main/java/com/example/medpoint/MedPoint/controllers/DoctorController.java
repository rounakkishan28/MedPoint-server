package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.advices.ApiResponse;
import com.example.medpoint.MedPoint.dtos.doctor.DoctorSearchDto;
import com.example.medpoint.MedPoint.dtos.doctor.DoctorUpdateDto;
import com.example.medpoint.MedPoint.dtos.doctor.DoctorUpgradationDto;
import com.example.medpoint.MedPoint.dtos.user.UserResponseDto;
import com.example.medpoint.MedPoint.services.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/doctor")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @PatchMapping(path = "/upgrade/{id}")
    public ResponseEntity<ApiResponse<UserResponseDto>> upgradeToDoctor(@PathVariable Long id, @RequestBody @Valid DoctorUpgradationDto doctorUpgradationDto) {
        UserResponseDto userResponseDto = doctorService.upgradeToDoctor(id, doctorUpgradationDto);
        ApiResponse<UserResponseDto> apiResponse = new ApiResponse<>(true, "Upgraded to Doctor Successfully", userResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @PatchMapping(path = "/{id}")
    public ResponseEntity<ApiResponse<UserResponseDto>> updateDoctor(@PathVariable Long id, @RequestBody @Valid DoctorUpdateDto doctorUpdateDto) {
        UserResponseDto userResponseDto = doctorService.updateDoctor(id, doctorUpdateDto);
        ApiResponse<UserResponseDto> apiResponse = new ApiResponse<>(true, "Doctor updated successfully", userResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @PostMapping(path = "/search")
    public ResponseEntity<ApiResponse<List<UserResponseDto>>> searchDoctors(@RequestBody @Valid DoctorSearchDto doctorSearchDto) {
        List<UserResponseDto> users = doctorService.searchDoctors(doctorSearchDto);
        ApiResponse<List<UserResponseDto>> apiResponse = new ApiResponse<>(true, "Doctor searched successfully", users);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
}
