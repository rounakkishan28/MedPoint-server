package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.advices.ApiResponse;
import com.example.medpoint.MedPoint.dtos.medicalRecord.MedicalRecordRequestDto;
import com.example.medpoint.MedPoint.dtos.medicalRecord.MedicalRecordResponseDto;
import com.example.medpoint.MedPoint.services.MedicalRecordService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class MedicalRecordControllerTest {

    @Mock
    private MedicalRecordService medicalRecordService;

    @InjectMocks
    private MedicalRecordController medicalRecordController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createMedicalRecord_ShouldReturnCreatedMedicalRecord() {
        MedicalRecordRequestDto requestDto = new MedicalRecordRequestDto(1L, 2L, 3L);
        MedicalRecordResponseDto responseDto = new MedicalRecordResponseDto(1L, 2L, 3L);

        when(medicalRecordService.createMedicalRecord(requestDto)).thenReturn(responseDto);

        ResponseEntity<ApiResponse<MedicalRecordResponseDto>> response = medicalRecordController.createMedicalRecord(requestDto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(true, response.getBody().getSuccess());
        assertEquals("Medical Record Created Successfully", response.getBody().getMessage());
        assertEquals(responseDto, response.getBody().getData());

        verify(medicalRecordService, times(1)).createMedicalRecord(requestDto);
    }

    @Test
    void getMedicalRecordById_ShouldReturnMedicalRecord() {
        Long recordId = 1L;
        MedicalRecordResponseDto responseDto = new MedicalRecordResponseDto(1L, 2L, 3L);

        when(medicalRecordService.getMedicalRecordById(recordId)).thenReturn(responseDto);

        ResponseEntity<ApiResponse<MedicalRecordResponseDto>> response = medicalRecordController.getMedicalRecordById(recordId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody().getSuccess());
        assertEquals("Medical Record Found", response.getBody().getMessage());
        assertEquals(responseDto, response.getBody().getData());

        verify(medicalRecordService, times(1)).getMedicalRecordById(recordId);
    }

    @Test
    void getUserMedicalRecords_ShouldReturnListOfMedicalRecords() {
        Long userId = 1L;
        List<MedicalRecordResponseDto> records = Arrays.asList(
                new MedicalRecordResponseDto(1L, 2L, 3L),
                new MedicalRecordResponseDto(1L, 3L, 4L)
        );

        when(medicalRecordService.getUserMedicalRecords(userId)).thenReturn(records);

        ResponseEntity<ApiResponse<List<MedicalRecordResponseDto>>> response = medicalRecordController.getUserMedicalRecords(userId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody().getSuccess());
        assertEquals("Medical Records successfully retrieved", response.getBody().getMessage());
        assertEquals(records, response.getBody().getData());

        verify(medicalRecordService, times(1)).getUserMedicalRecords(userId);
    }
}
