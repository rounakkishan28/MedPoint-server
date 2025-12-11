package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.advices.ApiResponse;
import com.example.medpoint.MedPoint.dtos.doctorSchedule.DoctorScheduleRequestDto;
import com.example.medpoint.MedPoint.dtos.doctorSchedule.DoctorScheduleResponseDto;
import com.example.medpoint.MedPoint.services.DoctorScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctor-schedule")
@RequiredArgsConstructor
public class DoctorScheduleController {

    private final DoctorScheduleService doctorScheduleService;

    @PostMapping
    public ResponseEntity<ApiResponse<DoctorScheduleResponseDto>> addSchedule(@RequestBody DoctorScheduleRequestDto doctorScheduleRequestDto) {
        DoctorScheduleResponseDto doctorScheduleResponseDto = doctorScheduleService.addDoctorSchedule(doctorScheduleRequestDto);
        ApiResponse<DoctorScheduleResponseDto> apiResponse = new ApiResponse<>(true, "Doctor Schedule Added Successfully", doctorScheduleResponseDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<ApiResponse<List<DoctorScheduleResponseDto>>> getDoctorSchedules(@PathVariable Long doctorId) {
        List<DoctorScheduleResponseDto> doctorScheduleResponseDtos = doctorScheduleService.getDoctorSchedules(doctorId);
        ApiResponse<List<DoctorScheduleResponseDto>> apiResponse = new ApiResponse<>(true, "Doctor Schedules Found", doctorScheduleResponseDtos);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DoctorScheduleResponseDto>> updateSchedule(@PathVariable Long id, @RequestBody @Valid DoctorScheduleRequestDto doctorScheduleRequestDto) {
        DoctorScheduleResponseDto doctorScheduleResponseDto = doctorScheduleService.updateSchedule(id, doctorScheduleRequestDto);
        ApiResponse<DoctorScheduleResponseDto> apiResponse = new ApiResponse<>(true, "Doctor Schedule Updated", doctorScheduleResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSchedule(@PathVariable Long id) {
        doctorScheduleService.removeDoctorSchedule(id);
        ApiResponse<Void> apiResponse = new ApiResponse<>(true, "Doctor Schedule Deleted", null);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
}
