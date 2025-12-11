package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.dtos.labTest.LabTestRequestDto;
import com.example.medpoint.MedPoint.dtos.labTest.LabTestResponseDto;
import com.example.medpoint.MedPoint.entities.enums.TestType;
import com.example.medpoint.MedPoint.services.LabTestService;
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

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class LabTestControllerTest {

    @Mock
    private LabTestService labTestService;

    @InjectMocks
    private LabTestController labTestController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(labTestController).build();

        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    private LabTestResponseDto mockResponse() {
        return LabTestResponseDto.builder()
                .patientId(1L)
                .doctorId(2L)
                .appointmentId(3L)
                .type(TestType.X_RAY)
                .paymentDone(true)
                .reportUrl("http://example.com/report.pdf")
                .createdAt(LocalDateTime.now())
                .build();
    }

    @Test
    void testCreateLabTest() throws Exception {

        LabTestRequestDto requestDto = LabTestRequestDto.builder()
                .patientId(1L)
                .doctorId(2L)
                .appointmentId(3L)
                .type(TestType.X_RAY)
                .build();

        when(labTestService.createLabTest(any(LabTestRequestDto.class)))
                .thenReturn(mockResponse());

        mockMvc.perform(post("/api/v1/lab-test")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Lab Test Created"))
                .andExpect(jsonPath("$.data.type").value("X_RAY"))
                .andExpect(jsonPath("$.data.patientId").value(1L));
    }

    @Test
    void testGetLabTestById() throws Exception {

        when(labTestService.getLabTestById(10L))
                .thenReturn(mockResponse());

        mockMvc.perform(get("/api/v1/lab-test/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Lab Test Found"))
                .andExpect(jsonPath("$.data.type").value("X_RAY"))
                .andExpect(jsonPath("$.data.doctorId").value(2L));
    }

    @Test
    void testGetPatientLabTests() throws Exception {

        when(labTestService.getPatientLabTests(5L))
                .thenReturn(List.of(mockResponse()));

        mockMvc.perform(get("/api/v1/lab-test/patient/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Patient Lab Tests Found"))
                .andExpect(jsonPath("$.data[0].patientId").value(1L));
    }

    @Test
    void testGetDoctorLabTests() throws Exception {

        when(labTestService.getDoctorLabTests(2L))
                .thenReturn(List.of(mockResponse()));

        mockMvc.perform(get("/api/v1/lab-test/doctor/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Doctor Lab Tests Found"))
                .andExpect(jsonPath("$.data[0].doctorId").value(2L));
    }
}
