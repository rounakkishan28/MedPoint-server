package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.advices.ApiResponse;
import com.example.medpoint.MedPoint.dtos.dashboard.AdminDashboard;
import com.example.medpoint.MedPoint.dtos.dashboard.DoctorDashboard;
import com.example.medpoint.MedPoint.services.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/doctor/{id}")
    public ResponseEntity<ApiResponse<DoctorDashboard>> getDoctorDashboard(@PathVariable Long id) {
        DoctorDashboard doctorDashboard = dashboardService.getDoctorDashboard(id);
        ApiResponse<DoctorDashboard> apiResponse = new ApiResponse<>(true, "Doctor Dashboard Fetched Successfully", doctorDashboard);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @GetMapping("/admin/{id}")
    public ResponseEntity<ApiResponse<AdminDashboard>> getAdminDashboard(@PathVariable Long id) {
        AdminDashboard adminDashboard = dashboardService.getAdminDashboard(id);
        ApiResponse<AdminDashboard> apiResponse = new ApiResponse<>(true, "Dashboard Fetched Successfully", adminDashboard);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
}
