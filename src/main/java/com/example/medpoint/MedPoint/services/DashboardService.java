package com.example.medpoint.MedPoint.services;

import com.example.medpoint.MedPoint.dtos.dashboard.AdminDashboard;
import com.example.medpoint.MedPoint.dtos.dashboard.DoctorDashboard;
import com.example.medpoint.MedPoint.entities.User;
import com.example.medpoint.MedPoint.entities.enums.PaymentStatus;
import com.example.medpoint.MedPoint.exceptions.ResourceNotFoundException;
import com.example.medpoint.MedPoint.exceptions.UnauthorizedException;
import com.example.medpoint.MedPoint.repositories.AppointmentRepository;
import com.example.medpoint.MedPoint.repositories.LabTestRepository;
import com.example.medpoint.MedPoint.repositories.PaymentRepository;
import com.example.medpoint.MedPoint.repositories.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@Transactional
@RequiredArgsConstructor
public class DashboardService {

    private final AppointmentRepository appointmentRepository;
    private final LabTestRepository labTestRepository;
    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    public DoctorDashboard getDoctorDashboard(Long userId) {
        User doctor = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + userId));
        if (!doctor.getIsDoctor()) throw new UnauthorizedException("User is not Doctor");
        Long totalAppointments = appointmentRepository.countByDoctorId(userId);
        Long totalLabTests = labTestRepository.countByAppointmentDoctorId(userId);
        Double totalEarnings = paymentRepository.getTotalEarningsByDoctor(userId, PaymentStatus.COMPLETED);
        return DoctorDashboard.builder()
                .totalAppointments(totalAppointments)
                .totalLabTests(totalLabTests)
                .totalEarnings(totalEarnings)
                .build();
    }

    public AdminDashboard getAdminDashboard(Long adminId) {
        User user = userRepository.findById(adminId)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id: " + adminId));
        if (!user.getIsAdmin()) throw new UnauthorizedException("User is not Admin");
        Long totalPatients = userRepository.countByIsDoctorFalse();
        Long totalDoctors = userRepository.countByIsDoctorTrue();
        Long totalAppointments = appointmentRepository.count();
        Long totalLabTests = labTestRepository.count();
        Double totalRevenue = paymentRepository.getTotalRevenue(PaymentStatus.COMPLETED);
        return AdminDashboard.builder()
                .totalPatients(totalPatients)
                .totalDoctors(totalDoctors)
                .totalAppointments(totalAppointments)
                .totalLabTests(totalLabTests)
                .totalRevenue(totalRevenue)
                .build();
    }
}
