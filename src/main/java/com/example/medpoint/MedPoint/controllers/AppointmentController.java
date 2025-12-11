package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.advices.ApiResponse;
import com.example.medpoint.MedPoint.dtos.appointment.AppointmentRequestDto;
import com.example.medpoint.MedPoint.dtos.appointment.AppointmentResponseDto;
import com.example.medpoint.MedPoint.entities.enums.AppointmentStatus;
import com.example.medpoint.MedPoint.services.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/appointment")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<AppointmentResponseDto>> createAppointment(@Valid @RequestBody AppointmentRequestDto appointmentRequestDto) {
        AppointmentResponseDto appointmentResponseDto = appointmentService.createAppointment(appointmentRequestDto);
        ApiResponse<AppointmentResponseDto> response = new ApiResponse<>(true, "Appointment Created Successfully", appointmentResponseDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AppointmentResponseDto>> getAppointmentById(@PathVariable Long id) {
        AppointmentResponseDto appointmentResponseDto = appointmentService.getAppointmentById(id);
        ApiResponse<AppointmentResponseDto> apiResponse = new ApiResponse<>(true, "Appointment found", appointmentResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<AppointmentResponseDto>> updateAppointmentStatus(@PathVariable Long id, @RequestParam AppointmentStatus status) {
        AppointmentResponseDto appointmentResponseDto = appointmentService.updateAppointmentStatus(id, status);
        ApiResponse<AppointmentResponseDto> apiResponse = new ApiResponse<>(true, "Status updated successfully", appointmentResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @GetMapping("/patient/{id}")
    public ResponseEntity<ApiResponse<List<AppointmentResponseDto>>> getPatientAppointments(@PathVariable Long id) {
        List<AppointmentResponseDto> appointments = appointmentService.getPatientAppointments(id);
        ApiResponse<List<AppointmentResponseDto>> apiResponse = new ApiResponse<>(true, "Patient appointments found", appointments);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @GetMapping("/doctor/{id}")
    public ResponseEntity<ApiResponse<List<AppointmentResponseDto>>> getDoctorAppointments(@PathVariable Long id) {
        List<AppointmentResponseDto> appointments = appointmentService.getDoctorAppointments(id);
        ApiResponse<List<AppointmentResponseDto>> apiResponse = new ApiResponse<>(true, "Doctor appointments found", appointments);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<AppointmentResponseDto>> cancelAppointment(@PathVariable Long id) {
        AppointmentResponseDto appointmentResponseDto = appointmentService.cancelAppointment(id);
        ApiResponse<AppointmentResponseDto> apiResponse = new ApiResponse<>(true, "Appointment cancelled successfully", appointmentResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
}
