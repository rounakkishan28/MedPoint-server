package com.example.medpoint.MedPoint.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final EmailService emailService;

    public void sendWelcomeNotification(String email, String fullName) {
        try {
            emailService.sendWelcomeEmail(email, fullName);
            log.info("Welcome email sent");
        } catch (Exception e) {
            log.error("Error sending Welcome email : {}", e.getMessage());
        }
    }

    public void sendPasswordResetNotification(String email, String resetToken) {
        try {
            emailService.sendPasswordResetEmail(email, resetToken);
            log.info("Password reset email sent");
        } catch (Exception e) {
            log.error("Error sending Password reset email : {}", e.getMessage());
        }
    }

    public void sendPasswordChangeNotification(String email) {
        try {
            emailService.sendPasswordChangeEmail(email);
            log.info("Password change email sent");
        } catch (Exception e) {
            log.error("Error sending Password change email : {}", e.getMessage());
        }
    }

    public void sendAppointmentCreationNotification(String email, String patientName, LocalDate date, LocalTime startTime, LocalTime endTime, String doctorName, String specialization) {
        try {
            emailService.sendAppointmentConfirmationEmail(email, patientName, date, startTime, endTime, doctorName, specialization);
            log.info("Appointment Creation Email Sent");
        } catch (Exception e) {
            log.error("Error sending Appointment creation email : {}", e.getMessage());
        }
    }

    public void sendAppointmentStatusUpdateNotification(String email, String patientName, String doctorName, LocalDate date) {
        try {
            emailService.sendAppointmentStatusUpdateEmail(email, patientName, doctorName, date);
            log.info("Appointment Update Email Sent");
        } catch (Exception e) {
            log.error("Error sending Appointment update email : {}", e.getMessage());
        }
    }

    public void sendAppointmentCancelNotification(String email, String patientName, String doctorName, LocalDate date) {
        try {
            emailService.sendAppointmentCancellationEmail(email, patientName, doctorName, date);
            log.info("Appointment Cancellation Email Sent");
        } catch (Exception e) {
            log.error("Error sending Appointment cancel email : {}", e.getMessage());
        }
    }

    public void sendAppointmentReminderNotification() {
        try {
            emailService.sendAppointmentRemainderEmail();
            log.info("Appointment reminder email sent");
        } catch (Exception e) {
            log.error("Error sending Appointment reminder email : {}", e.getMessage());
        }
    }
}
