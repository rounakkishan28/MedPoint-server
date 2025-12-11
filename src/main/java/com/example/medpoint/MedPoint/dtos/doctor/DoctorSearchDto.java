package com.example.medpoint.MedPoint.dtos.doctor;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorSearchDto {

    private String specialization;
    private LocalDate date;
}
