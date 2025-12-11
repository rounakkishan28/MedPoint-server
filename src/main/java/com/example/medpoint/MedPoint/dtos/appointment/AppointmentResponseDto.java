package com.example.medpoint.MedPoint.dtos.appointment;

import com.example.medpoint.MedPoint.entities.enums.AppointmentStatus;
import com.example.medpoint.MedPoint.entities.enums.AppointmentType;
import com.example.medpoint.MedPoint.entities.enums.TestType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentResponseDto {

    private Long id;
    private Long patientId;
    private Long doctorId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private AppointmentStatus status;
    private AppointmentType type;
    private List<String> symptoms;
    private String prescription;
    private List<TestType> tests;
}
