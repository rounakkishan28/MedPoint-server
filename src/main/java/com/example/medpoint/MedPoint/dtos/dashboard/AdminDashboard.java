package com.example.medpoint.MedPoint.dtos.dashboard;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminDashboard {

    private Long totalPatients;
    private Long totalDoctors;
    private Long totalAppointments;
    private Long totalLabTests;
    private Double totalRevenue;
}
