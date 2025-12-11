package com.example.medpoint.MedPoint.dtos.labTest;

import com.example.medpoint.MedPoint.entities.enums.TestType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LabTestResponseDto {

    private Long patientId;
    private Long doctorId;
    private Long appointmentId;
    private TestType type;
    private Boolean paymentDone;
    private String reportUrl;
    private LocalDateTime createdAt;
}
