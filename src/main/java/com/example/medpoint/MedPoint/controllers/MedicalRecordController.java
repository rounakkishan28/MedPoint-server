package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.advices.ApiResponse;
import com.example.medpoint.MedPoint.dtos.medicalRecord.MedicalRecordRequestDto;
import com.example.medpoint.MedPoint.dtos.medicalRecord.MedicalRecordResponseDto;
import com.example.medpoint.MedPoint.services.MedicalRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/medical-record")
@RequiredArgsConstructor
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    @PostMapping
    public ResponseEntity<ApiResponse<MedicalRecordResponseDto>> createMedicalRecord(@RequestBody @Valid MedicalRecordRequestDto medicalRecordRequestDto) {
        MedicalRecordResponseDto medicalRecordResponseDto = medicalRecordService.createMedicalRecord(medicalRecordRequestDto);
        ApiResponse<MedicalRecordResponseDto> apiResponse = new ApiResponse<>(true, "Medical Record Created Successfully", medicalRecordResponseDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MedicalRecordResponseDto>> getMedicalRecordById(@PathVariable Long id) {
        MedicalRecordResponseDto medicalRecordResponseDto = medicalRecordService.getMedicalRecordById(id);
        ApiResponse<MedicalRecordResponseDto> apiResponse = new ApiResponse<>(true, "Medical Record Found", medicalRecordResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<MedicalRecordResponseDto>>> getUserMedicalRecords(@PathVariable Long userId) {
        List<MedicalRecordResponseDto> medicalRecordResponseDtos = medicalRecordService.getUserMedicalRecords(userId);
        ApiResponse<List<MedicalRecordResponseDto>> apiResponse = new ApiResponse<>(true, "Medical Records successfully retrieved", medicalRecordResponseDtos);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
}
