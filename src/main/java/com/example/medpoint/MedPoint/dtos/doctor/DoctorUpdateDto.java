package com.example.medpoint.MedPoint.dtos.doctor;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorUpdateDto {

    private String specialization;
    private String qualification;
    private Integer experienceYears;
    private Double consultationFee;
}
