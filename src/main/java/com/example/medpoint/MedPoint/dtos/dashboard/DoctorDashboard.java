package com.example.medpoint.MedPoint.dtos.dashboard;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorDashboard {

    private Long totalAppointments;
    private Long totalLabTests;
    private Double totalEarnings;
}
