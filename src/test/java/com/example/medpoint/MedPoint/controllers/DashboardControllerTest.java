package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.dtos.dashboard.AdminDashboard;
import com.example.medpoint.MedPoint.dtos.dashboard.DoctorDashboard;
import com.example.medpoint.MedPoint.services.DashboardService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class DashboardControllerTest {

    @Mock
    private DashboardService dashboardService;

    @InjectMocks
    private DashboardController dashboardController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(dashboardController).build();
        objectMapper = new ObjectMapper();
    }

    private DoctorDashboard mockDoctorDashboard() {
        return DoctorDashboard.builder()
                .totalAppointments(15L)
                .totalLabTests(10L)
                .totalEarnings(1000D)
                .build();
    }

    private AdminDashboard mockAdminDashboard() {
        return AdminDashboard.builder()
                .totalPatients(120L)
                .totalDoctors(30L)
                .totalAppointments(450L)
                .totalLabTests(300L)
                .totalRevenue(30000D)
                .build();
    }

    @Test
    void testGetDoctorDashboard() throws Exception {
        DoctorDashboard dashboard = mockDoctorDashboard();

        when(dashboardService.getDoctorDashboard(1L)).thenReturn(dashboard);

        mockMvc.perform(get("/api/v1/dashboard/doctor/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Doctor Dashboard Fetched Successfully"))
                .andExpect(jsonPath("$.data.totalAppointments").value(15L))
                .andExpect(jsonPath("$.data.totalLabTests").value(10L))
                .andExpect(jsonPath("$.data.totalEarnings").value(1000D));
    }

    @Test
    void testGetAdminDashboard() throws Exception {
        AdminDashboard dashboard = mockAdminDashboard();

        when(dashboardService.getAdminDashboard(1L)).thenReturn(dashboard);

        mockMvc.perform(get("/api/v1/dashboard/admin/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Dashboard Fetched Successfully"))
                .andExpect(jsonPath("$.data.totalPatients").value(120L))
                .andExpect(jsonPath("$.data.totalDoctors").value(30L))
                .andExpect(jsonPath("$.data.totalAppointments").value(450L))
                .andExpect(jsonPath("$.data.totalLabTests").value(300L))
                .andExpect(jsonPath("$.data.totalRevenue").value(30000D));
    }
}
