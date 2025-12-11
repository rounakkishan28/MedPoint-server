package com.example.medpoint.MedPoint.dtos.medicalRecord;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MedicalRecordRequestDto {

    private Long userId;
    private Long appointmentId;
    private Long labTestId;
}
