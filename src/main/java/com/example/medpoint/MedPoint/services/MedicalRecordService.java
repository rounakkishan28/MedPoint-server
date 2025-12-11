package com.example.medpoint.MedPoint.services;

import com.example.medpoint.MedPoint.dtos.medicalRecord.MedicalRecordRequestDto;
import com.example.medpoint.MedPoint.dtos.medicalRecord.MedicalRecordResponseDto;
import com.example.medpoint.MedPoint.entities.Appointment;
import com.example.medpoint.MedPoint.entities.LabTest;
import com.example.medpoint.MedPoint.entities.MedicalRecord;
import com.example.medpoint.MedPoint.entities.User;
import com.example.medpoint.MedPoint.exceptions.ResourceNotFoundException;
import com.example.medpoint.MedPoint.repositories.AppointmentRepository;
import com.example.medpoint.MedPoint.repositories.LabTestRepository;
import com.example.medpoint.MedPoint.repositories.MedicalRecordRepository;
import com.example.medpoint.MedPoint.repositories.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MedicalRecordService {

    private ModelMapper modelMapper;
    private final UserRepository userRepository;
    private final MedicalRecordRepository medicalRecordRepository;
    private final AppointmentRepository appointmentRepository;
    private final LabTestRepository labTestRepository;

    public MedicalRecordResponseDto createMedicalRecord(MedicalRecordRequestDto medicalRecordRequestDto) {
        User user = userRepository.findById(medicalRecordRequestDto.getUserId())
                .orElseThrow(()-> new ResourceNotFoundException("User not found with id: " + medicalRecordRequestDto.getUserId()));
        Appointment appointment = appointmentRepository.findById(medicalRecordRequestDto.getAppointmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + medicalRecordRequestDto.getAppointmentId()));
        LabTest labTest = labTestRepository.findById(medicalRecordRequestDto.getLabTestId())
                .orElseThrow(() -> new ResourceNotFoundException("LabTest not found with id: " + medicalRecordRequestDto.getLabTestId()));
        MedicalRecord medicalRecord = modelMapper.map(medicalRecordRequestDto, MedicalRecord.class);
        medicalRecord.setUser(user);
        medicalRecord.setAppointment(appointment);
        medicalRecord.setLabTest(labTest);
        MedicalRecordResponseDto medicalRecordResponseDto = modelMapper.map(medicalRecord, MedicalRecordResponseDto.class);
        medicalRecordResponseDto.setUserId(user.getId());
        medicalRecordResponseDto.setAppointmentId(appointment.getId());
        medicalRecordResponseDto.setLabTestId(labTest.getId());
        return medicalRecordResponseDto;

    }

    public MedicalRecordResponseDto getMedicalRecordById(Long id) {
        MedicalRecord medicalRecord = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MedicalRecord not found with id: " + id));
        MedicalRecordResponseDto medicalRecordResponseDto = modelMapper.map(medicalRecord, MedicalRecordResponseDto.class);
        medicalRecordResponseDto.setUserId(medicalRecord.getUser().getId());
        medicalRecordResponseDto.setAppointmentId(medicalRecord.getAppointment().getId());
        medicalRecordResponseDto.setLabTestId(medicalRecord.getLabTest().getId());
        return medicalRecordResponseDto;
    }

    public List<MedicalRecordResponseDto> getUserMedicalRecords(Long userId) {
        return medicalRecordRepository.findByUserId(userId)
                .stream()
                .map(medicalRecord -> MedicalRecordResponseDto
                        .builder()
                        .userId(medicalRecord.getUser().getId())
                        .appointmentId(medicalRecord.getId())
                        .labTestId(medicalRecord.getLabTest() != null ? medicalRecord.getLabTest().getId() : null)
                        .build()
                ).toList();
    }
}
