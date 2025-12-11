package com.example.medpoint.MedPoint.services;

import com.example.medpoint.MedPoint.dtos.appointment.AppointmentRequestDto;
import com.example.medpoint.MedPoint.dtos.appointment.AppointmentResponseDto;
import com.example.medpoint.MedPoint.entities.Appointment;
import com.example.medpoint.MedPoint.entities.User;
import com.example.medpoint.MedPoint.entities.enums.AppointmentStatus;
import com.example.medpoint.MedPoint.exceptions.ResourceNotFoundException;
import com.example.medpoint.MedPoint.repositories.AppointmentRepository;
import com.example.medpoint.MedPoint.repositories.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class AppointmentService {

    private ModelMapper modelMapper;
    private final UserRepository userRepository;
    private final AppointmentRepository appointmentRepository;
    private final NotificationService notificationService;

    public AppointmentResponseDto createAppointment(AppointmentRequestDto appointmentRequestDto) {
        if (appointmentRequestDto.getPatientId().equals(appointmentRequestDto.getDoctorId())) {
            throw new IllegalArgumentException("Patient and Doctor Ids must not be the same");
        }
        User patient = userRepository.findById(appointmentRequestDto.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + appointmentRequestDto.getPatientId()));
        User doctor = userRepository.findById(appointmentRequestDto.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + appointmentRequestDto.getDoctorId()));
        Appointment appointment = modelMapper.map(appointmentRequestDto, Appointment.class);
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setStatus(AppointmentStatus.PENDING);
        appointmentRepository.save(appointment);
        notificationService.sendAppointmentCreationNotification(patient.getEmail(), patient.getFullName(), appointment.getDate(), appointment.getStartTime(), appointment.getEndTime(), doctor.getFullName(), doctor.getSpecialization());
        AppointmentResponseDto appointmentResponseDto = modelMapper.map(appointment, AppointmentResponseDto.class);
        appointmentResponseDto.setPatientId(patient.getId());
        appointmentResponseDto.setDoctorId(doctor.getId());
        return appointmentResponseDto;
    }

    public AppointmentResponseDto getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + id));
        AppointmentResponseDto appointmentResponseDto = modelMapper.map(appointment, AppointmentResponseDto.class);
        appointmentResponseDto.setPatientId(appointment.getPatient().getId());
        appointmentResponseDto.setDoctorId(appointment.getDoctor().getId());
        return appointmentResponseDto;
    }

    public AppointmentResponseDto updateAppointmentStatus(Long id, AppointmentStatus status) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + id));
        appointment.setStatus(status);
        appointmentRepository.save(appointment);
        notificationService.sendAppointmentStatusUpdateNotification(appointment.getPatient().getEmail(), appointment.getPatient().getFullName(), appointment.getDoctor().getFullName(), appointment.getDate());
        AppointmentResponseDto appointmentResponseDto = modelMapper.map(appointment, AppointmentResponseDto.class);
        appointmentResponseDto.setPatientId(appointment.getPatient().getId());
        appointmentResponseDto.setDoctorId(appointment.getDoctor().getId());
        return appointmentResponseDto;
    }

    public List<AppointmentResponseDto> getPatientAppointments(Long patientId) {
        return appointmentRepository
                .findByPatientId(patientId)
                .stream()
                .map(appointment -> {
                    AppointmentResponseDto appointmentResponseDto = modelMapper.map(appointment, AppointmentResponseDto.class);
                    appointmentResponseDto.setPatientId(appointment.getPatient().getId());
                    appointmentResponseDto.setDoctorId(appointment.getDoctor().getId());
                    return appointmentResponseDto;
                }).toList();
    }

    public List<AppointmentResponseDto> getDoctorAppointments(Long doctorId) {
        return appointmentRepository
                .findByDoctorId(doctorId)
                .stream()
                .map(appointment -> {
                    AppointmentResponseDto appointmentResponseDto = modelMapper.map(appointment, AppointmentResponseDto.class);
                    appointmentResponseDto.setPatientId(appointment.getPatient().getId());
                    appointmentResponseDto.setDoctorId(appointment.getDoctor().getId());
                    return appointmentResponseDto;
                }).toList();
    }

    public AppointmentResponseDto cancelAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + id));
        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepository.save(appointment);
        notificationService.sendAppointmentCancelNotification(appointment.getPatient().getEmail(), appointment.getPatient().getFullName(), appointment.getDoctor().getFullName(), appointment.getDate());
        AppointmentResponseDto appointmentResponseDto = modelMapper.map(appointment, AppointmentResponseDto.class);
        appointmentResponseDto.setPatientId(appointment.getPatient().getId());
        appointmentResponseDto.setDoctorId(appointment.getDoctor().getId());
        return appointmentResponseDto;
    }
}
