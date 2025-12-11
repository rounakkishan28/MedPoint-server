package com.example.medpoint.MedPoint.dtos.doctor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorUpgradationDto {

    @NotBlank(message = "License Number is required")
    private String licenseNumber;

    @NotBlank(message = "Specialization is required")
    private String specialization;

    @NotBlank(message = "Qualification is required")
    private String qualification;

    @NotNull(message = "Experience Years is required")
    private Integer experienceYears;

    @NotNull(message = "Consultation fee is required")
    private Double consultationFee;
}
