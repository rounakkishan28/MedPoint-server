package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.dtos.appointment.AppointmentRequestDto;
import com.example.medpoint.MedPoint.dtos.appointment.AppointmentResponseDto;
import com.example.medpoint.MedPoint.entities.enums.AppointmentStatus;
import com.example.medpoint.MedPoint.entities.enums.AppointmentType;
import com.example.medpoint.MedPoint.entities.enums.TestType;
import com.example.medpoint.MedPoint.services.AppointmentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class AppointmentControllerTest {

    @Mock
    private AppointmentService appointmentService;

    @InjectMocks
    private AppointmentController appointmentController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(appointmentController).build();

        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule()); // Support LocalDate & LocalTime
    }

    private AppointmentResponseDto mockResponse() {
        return AppointmentResponseDto.builder()
                .id(1L)
                .patientId(10L)
                .doctorId(20L)
                .date(LocalDate.of(2025, 1, 15))
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(9, 30))
                .status(AppointmentStatus.SCHEDULED)
                .type(AppointmentType.CONSULTATION)
                .symptoms(List.of("Headache", "Fever"))
                .prescription("Vitamin C")
                .tests(List.of(TestType.X_RAY))
                .build();
    }


    @Test
    void testCreateAppointment() throws Exception {
        AppointmentRequestDto requestDto = AppointmentRequestDto.builder()
                .patientId(10L)
                .doctorId(20L)
                .date(LocalDate.of(2025, 1, 15))
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(9, 30))
                .type(AppointmentType.CONSULTATION)
                .symptoms(List.of("Headache"))
                .build();

        AppointmentResponseDto responseDto = mockResponse();

        when(appointmentService.createAppointment(any(AppointmentRequestDto.class)))
                .thenReturn(responseDto);

        mockMvc.perform(post("/api/v1/appointment")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Appointment Created Successfully"))
                .andExpect(jsonPath("$.data.id").value(1L))
                .andExpect(jsonPath("$.data.type").value("CONSULTATION"));
    }


    @Test
    void testGetAppointmentById() throws Exception {
        AppointmentResponseDto responseDto = mockResponse();

        when(appointmentService.getAppointmentById(1L)).thenReturn(responseDto);

        mockMvc.perform(get("/api/v1/appointment/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(1L))
                .andExpect(jsonPath("$.data.status").value("SCHEDULED"))
                .andExpect(jsonPath("$.data.symptoms[0]").value("Headache"))
                .andExpect(jsonPath("$.message").value("Appointment found"));
    }


    @Test
    void testUpdateAppointmentStatus() throws Exception {
        AppointmentResponseDto updated = mockResponse();
        updated.setStatus(AppointmentStatus.COMPLETED);

        when(appointmentService.updateAppointmentStatus(eq(1L), eq(AppointmentStatus.COMPLETED)))
                .thenReturn(updated);

        mockMvc.perform(patch("/api/v1/appointment/1/status")
                        .param("status", "COMPLETED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.status").value("COMPLETED"))
                .andExpect(jsonPath("$.message").value("Status updated successfully"));
    }


    @Test
    void testGetPatientAppointments() throws Exception {
        List<AppointmentResponseDto> appointments = List.of(mockResponse());

        when(appointmentService.getPatientAppointments(10L)).thenReturn(appointments);

        mockMvc.perform(get("/api/v1/appointment/patient/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].patientId").value(10L))
                .andExpect(jsonPath("$.data[0].type").value("CONSULTATION"))
                .andExpect(jsonPath("$.message").value("Patient appointments found"));
    }


    @Test
    void testGetDoctorAppointments() throws Exception {
        List<AppointmentResponseDto> appointments = List.of(mockResponse());

        when(appointmentService.getDoctorAppointments(20L)).thenReturn(appointments);

        mockMvc.perform(get("/api/v1/appointment/doctor/20"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].doctorId").value(20L))
                .andExpect(jsonPath("$.data[0].symptoms[1]").value("Fever"))
                .andExpect(jsonPath("$.message").value("Doctor appointments found"));
    }


    @Test
    void testCancelAppointment() throws Exception {
        AppointmentResponseDto cancelled = mockResponse();
        cancelled.setStatus(AppointmentStatus.CANCELLED);

        when(appointmentService.cancelAppointment(1L)).thenReturn(cancelled);

        mockMvc.perform(delete("/api/v1/appointment/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.status").value("CANCELLED"))
                .andExpect(jsonPath("$.message").value("Appointment cancelled successfully"));
    }
}
