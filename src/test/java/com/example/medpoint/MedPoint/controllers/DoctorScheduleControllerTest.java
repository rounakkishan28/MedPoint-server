package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.dtos.doctorSchedule.DoctorScheduleRequestDto;
import com.example.medpoint.MedPoint.dtos.doctorSchedule.DoctorScheduleResponseDto;
import com.example.medpoint.MedPoint.services.DoctorScheduleService;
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

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class DoctorScheduleControllerTest {

    @Mock
    private DoctorScheduleService doctorScheduleService;

    @InjectMocks
    private DoctorScheduleController doctorScheduleController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(doctorScheduleController).build();

        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    private DoctorScheduleResponseDto mockResponse() {
        return DoctorScheduleResponseDto.builder()
                .doctorId(1L)
                .dayOfWeek(DayOfWeek.MONDAY)
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(17, 0))
                .build();
    }

    @Test
    void testAddSchedule() throws Exception {

        DoctorScheduleRequestDto requestDto = DoctorScheduleRequestDto.builder()
                .doctorId(1L)
                .dayOfWeek(DayOfWeek.MONDAY)
                .startTime(LocalTime.of(9, 0))
                .endTime(LocalTime.of(17, 0))
                .build();

        when(doctorScheduleService.addDoctorSchedule(any(DoctorScheduleRequestDto.class)))
                .thenReturn(mockResponse());

        mockMvc.perform(post("/api/v1/doctor-schedule")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Doctor Schedule Added Successfully"))
                .andExpect(jsonPath("$.data.dayOfWeek").value("MONDAY"));
    }

    @Test
    void testGetDoctorSchedules() throws Exception {

        when(doctorScheduleService.getDoctorSchedules(1L))
                .thenReturn(List.of(mockResponse()));

        mockMvc.perform(get("/api/v1/doctor-schedule/doctor/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Doctor Schedules Found"))
                .andExpect(jsonPath("$.data[0].dayOfWeek").value("MONDAY"));
    }

    @Test
    void testUpdateSchedule() throws Exception {

        DoctorScheduleRequestDto requestDto = DoctorScheduleRequestDto.builder()
                .doctorId(1L)
                .dayOfWeek(DayOfWeek.TUESDAY)
                .startTime(LocalTime.of(10, 0))
                .endTime(LocalTime.of(18, 0))
                .build();

        DoctorScheduleResponseDto updatedResponse = DoctorScheduleResponseDto.builder()
                .doctorId(1L)
                .dayOfWeek(DayOfWeek.TUESDAY)
                .startTime(LocalTime.of(10, 0))
                .endTime(LocalTime.of(18, 0))
                .build();

        when(doctorScheduleService.updateSchedule(eq(1L), any(DoctorScheduleRequestDto.class)))
                .thenReturn(updatedResponse);

        mockMvc.perform(put("/api/v1/doctor-schedule/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Doctor Schedule Updated"))
                .andExpect(jsonPath("$.data.dayOfWeek").value("TUESDAY"));
    }

    @Test
    void testDeleteSchedule() throws Exception {

        doNothing().when(doctorScheduleService).removeDoctorSchedule(1L);

        mockMvc.perform(get("/api/v1/doctor-schedule/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Doctor Schedule Deleted"));
    }
}
