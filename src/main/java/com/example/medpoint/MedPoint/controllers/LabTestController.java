package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.advices.ApiResponse;
import com.example.medpoint.MedPoint.dtos.labTest.LabTestRequestDto;
import com.example.medpoint.MedPoint.dtos.labTest.LabTestResponseDto;
import com.example.medpoint.MedPoint.services.LabTestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lab-test")
@RequiredArgsConstructor
public class LabTestController {

    private final LabTestService labTestService;

    @PostMapping
    public ResponseEntity<ApiResponse<LabTestResponseDto>> createLabTest(@RequestBody LabTestRequestDto labTestRequestDto) {
        LabTestResponseDto labTestResponseDto = labTestService.createLabTest(labTestRequestDto);
        ApiResponse<LabTestResponseDto> apiResponse = new ApiResponse<>(true, "Lab Test Created", labTestResponseDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LabTestResponseDto>> getLabTestById(@PathVariable Long id) {
        LabTestResponseDto labTestResponseDto = labTestService.getLabTestById(id);
        ApiResponse<LabTestResponseDto> apiResponse = new ApiResponse<>(true, "Lab Test Found", labTestResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @GetMapping("/patient/{id}")
    public ResponseEntity<ApiResponse<List<LabTestResponseDto>>> getPatientLabTests(@PathVariable Long id) {
        List<LabTestResponseDto> labTestResponseDtos = labTestService.getPatientLabTests(id);
        ApiResponse<List<LabTestResponseDto>> apiResponse = new ApiResponse<>(true, "Patient Lab Tests Found", labTestResponseDtos);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @GetMapping("/doctor/{id}")
    public ResponseEntity<ApiResponse<List<LabTestResponseDto>>> getDoctorLabTests(@PathVariable Long id) {
        List<LabTestResponseDto> labTestResponseDtos = labTestService.getDoctorLabTests(id);
        ApiResponse<List<LabTestResponseDto>> apiResponse = new ApiResponse<>(true, "Doctor Lab Tests Found", labTestResponseDtos);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
}
