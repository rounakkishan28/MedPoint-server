package com.example.medpoint.MedPoint.services;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
@Slf4j
public class EmailService {

    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Value("${spring.application.name}")
    private String appName;

    private void sendSimpleEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }

    public void sendWelcomeEmail(String email, String fullName) {
        try {
            String subject = "Welcome to " + appName;
            String body = buildWelcomeEmailBody(fullName);
            sendSimpleEmail(email, subject, body);
            log.info("Welcome email send to: {}", appName);
        } catch (Exception e) {
            log.error("Error sending welcome email to: {}", email);
        }
    }

    public void sendPasswordResetEmail(String email, String resetToken) {
        // send
        try {
            String subject = "Password reset request - " + appName;
            String body = buildPasswordResetBody(resetToken);
            sendSimpleEmail(email, subject, body);
            log.info("Password reset email send to: {}", email);
        } catch (Exception e) {
            log.error("Error sending password reset email to: {}", email);
        }
    }

    public void sendPasswordChangeEmail(String email) {
        try {
            String subject = "Password change request - " + appName;
            String body = buildPasswordChangeBody();
            sendSimpleEmail(email, subject, body);
            log.info("Password change email send to: {}", email);
        } catch (Exception e) {
            log.error("Error sending password change email to: {}", email);
        }
    }

    public void sendAppointmentConfirmationEmail(String email, String patientName, LocalDate date, LocalTime startTime, LocalTime endTime, String doctorName, String specialization) {
        try {
            String subject = "Appointment Confirmation - " + appName;
            String body = buildAppointmentCreationBody(patientName, date, startTime, endTime, doctorName, specialization);
            sendSimpleEmail(email, subject, body);
            log.info("Appointment Confirmation email sent to: {}", email);
        } catch (Exception e) {
            log.error("Error sending appointment confirmation email to: {}", email);
        }
    }

    public void sendAppointmentRemainderEmail() {
        // send
    }

    public void sendAppointmentCancellationEmail(String email, String patientName, String doctorName, LocalDate date) {
        try {
            String subject =  "Appointment Cancellation - " + appName;
            String body = buildAppointmentCancellationBody(patientName, doctorName, date);
            sendSimpleEmail(email, subject, body);
            log.info("Appointment Cancellation email send to: {}", email);
        } catch (Exception e) {
            log.error("Error sending appointment cancellation email to: {}", email);
        }
    }

    public void sendAppointmentStatusUpdateEmail(String email, String patientName, String doctorName, LocalDate date) {
        try {
            String subject = "Appointment Status Update - " + appName;
            String body = buildAppointmentStatusUpdateBody(patientName, doctorName, date);
            sendSimpleEmail(email, subject, body);
            log.info("Appointment Status Update email send to: {}", email);
        } catch (Exception e) {
            log.error("Error sending appointment status update email to: {}", email);
        }
    }

    private String buildWelcomeEmailBody(String fullName) {
        return String.format("""
            Dear %s,
            
            Welcome to %s!
            
            Thank you for registering with us. We're excited to have you as part of our healthcare community.
            
            You can now:
            • Book appointments with our qualified doctors
            • View your medical records
            • Manage your health information
            • Receive appointment reminders
            
            If you have any questions or need assistance, please don't hesitate to contact our support team.
            
            Stay healthy!
            
            Best regards,
            %s Team
            """,
                fullName,
                appName,
                appName
        );
    }

    private String buildPasswordResetBody(String resetToken) {
        return String.format("""
            Dear User,
            
            We received a request to reset your password for your %s account.
            
            Your password reset token is: %s
            
            This token will expire in 15 minutes.
            
            If you did not request a password reset, please ignore this email or contact support if you have concerns.
            
            Best regards,
            %s Team
            """,
                appName,
                resetToken,
                appName
        );
    }

    private String buildPasswordChangeBody() {
        return String.format("""
            Dear User,
           \s
            Your password has been changed.
           \s
            If you have any questions or need any assistance, please don't hesitate to contact our support team.
           \s
            Stay healthy!
           \s
            Best regards,
            %s Team
       \s""",
                appName
        );
    }

    private String buildAppointmentCreationBody(String patientName, LocalDate date, LocalTime startTime, LocalTime endTime, String doctorName, String specialization) {
        return String.format("""
            Dear %s,
            
            Your appointment has been successfully confirmed!
            
            Appointment Details:
            -------------------
            Date: %s
            StartTime: %s
            EndTime: %s
            Doctor: Dr. %s
            Specialization: %s
            
            Please arrive 15 minutes before your scheduled time.
            
            If you need to reschedule or cancel, please contact us at least 24 hours in advance.
            
            Thank you for choosing %s!
            
            Best regards,
            %s Team
            """,
                patientName,
                date,
                startTime,
                endTime,
                doctorName,
                specialization,
                appName,
                appName
        );
    }

    private String buildAppointmentStatusUpdateBody(String patientName, String doctorName, LocalDate date) {
        return String.format("""
            Dear %s,
            
            Your appointment status has been updated.
            
            Updated Appointment Details:
            --------------------------
            Doctor: Dr. %s
            Date: %s
            
            If you have any questions, please contact us.
            
            Best regards,
            %s Team
            """,
                patientName,
                doctorName,
                date,
                appName
        );
    }

    private String buildAppointmentCancellationBody(String patientName, String doctorName, LocalDate date) {
        return String.format("""
            Dear %s,
            
            Your appointment has been cancelled.
            
            Cancelled Appointment Details:
            --------------------------
            Doctor: Dr. %s
            Date : %s
            
            If you have any questions, please contact us.
            
            Best regards,
            %s Team
            """,
                patientName,
                doctorName,
                date,
                appName
        );
    }
}
