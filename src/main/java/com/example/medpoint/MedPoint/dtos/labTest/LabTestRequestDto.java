package com.example.medpoint.MedPoint.dtos.labTest;

import com.example.medpoint.MedPoint.entities.enums.TestType;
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
public class LabTestRequestDto {

    @NotNull(message = "Patient_id is required")
    private Long patientId;

    @NotNull(message = "Doctor_id is required")
    private Long doctorId;

    @NotNull(message = "Appointment_id is required")
    private Long appointmentId;

    @NotNull(message = "Test type is required")
    private TestType type;
}
