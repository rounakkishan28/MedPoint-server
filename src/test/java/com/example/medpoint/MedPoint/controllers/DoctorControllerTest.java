package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.dtos.doctor.DoctorSearchDto;
import com.example.medpoint.MedPoint.dtos.doctor.DoctorUpdateDto;
import com.example.medpoint.MedPoint.dtos.doctor.DoctorUpgradationDto;
import com.example.medpoint.MedPoint.dtos.user.UserResponseDto;
import com.example.medpoint.MedPoint.services.DoctorService;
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
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class DoctorControllerTest {

    @Mock
    private DoctorService doctorService;

    @InjectMocks
    private DoctorController doctorController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(doctorController).build();

        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    private UserResponseDto mockUserResponse() {
        return UserResponseDto.builder()
                .id(1L)
                .email("doctor@test.com")
                .fullName("John Doe")
                .isDoctor(true)
                .licenseNumber("LIC123")
                .specialization("Cardiology")
                .qualification("MD")
                .experienceYears(10)
                .consultationFee(500.0)
                .build();
    }

    @Test
    void testUpgradeToDoctor() throws Exception {

        DoctorUpgradationDto dto = DoctorUpgradationDto.builder()
                .licenseNumber("LIC123")
                .specialization("Cardiology")
                .qualification("MBBS")
                .experienceYears(5)
                .consultationFee(300.0)
                .build();

        UserResponseDto responseDto = mockUserResponse();

        when(doctorService.upgradeToDoctor(eq(1L), any(DoctorUpgradationDto.class)))
                .thenReturn(responseDto);

        mockMvc.perform(patch("/api/v1/doctor/upgrade/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Upgraded to Doctor Successfully"))
                .andExpect(jsonPath("$.data.email").value("doctor@test.com"))
                .andExpect(jsonPath("$.data.specialization").value("Cardiology"));
    }

    @Test
    void testUpdateDoctor() throws Exception {

        DoctorUpdateDto updateDto = DoctorUpdateDto.builder()
                .specialization("Dermatology")
                .qualification("MD")
                .experienceYears(12)
                .consultationFee(400.0)
                .build();

        UserResponseDto responseDto = mockUserResponse();

        when(doctorService.updateDoctor(eq(1L), any(DoctorUpdateDto.class)))
                .thenReturn(responseDto);

        mockMvc.perform(patch("/api/v1/doctor/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Doctor updated successfully"))
                .andExpect(jsonPath("$.data.email").value("doctor@test.com"))
                .andExpect(jsonPath("$.data.isDoctor").value(true));
    }

    @Test
    void testSearchDoctors() throws Exception {

        DoctorSearchDto searchDto = DoctorSearchDto.builder()
                .specialization("Cardiology")
                .date(LocalDate.now())
                .build();

        UserResponseDto doctor1 = mockUserResponse();
        UserResponseDto doctor2 = UserResponseDto.builder()
                .id(2L)
                .email("newdoc@test.com")
                .fullName("Alice Smith")
                .isDoctor(true)
                .specialization("Cardiology")
                .build();

        when(doctorService.searchDoctors(any(DoctorSearchDto.class)))
                .thenReturn(List.of(doctor1, doctor2));

        mockMvc.perform(post("/api/v1/doctor/search")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(searchDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Doctor searched successfully"))
                .andExpect(jsonPath("$.data[0].email").value("doctor@test.com"))
                .andExpect(jsonPath("$.data[1].email").value("newdoc@test.com"));
    }
}
