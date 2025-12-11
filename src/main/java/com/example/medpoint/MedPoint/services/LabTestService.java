package com.example.medpoint.MedPoint.services;

import com.example.medpoint.MedPoint.dtos.labTest.LabTestRequestDto;
import com.example.medpoint.MedPoint.dtos.labTest.LabTestResponseDto;
import com.example.medpoint.MedPoint.entities.Appointment;
import com.example.medpoint.MedPoint.entities.LabTest;
import com.example.medpoint.MedPoint.entities.User;
import com.example.medpoint.MedPoint.exceptions.ResourceNotFoundException;
import com.example.medpoint.MedPoint.repositories.AppointmentRepository;
import com.example.medpoint.MedPoint.repositories.LabTestRepository;
import com.example.medpoint.MedPoint.repositories.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class LabTestService {

    private ModelMapper modelMapper;
    private UserRepository userRepository;
    private final AppointmentRepository appointmentRepository;
    private final LabTestRepository labTestRepository;

    public LabTestResponseDto createLabTest(LabTestRequestDto labTestRequestDto) {
        if (labTestRequestDto.getPatientId().equals(labTestRequestDto.getDoctorId())) throw new IllegalArgumentException("Patient and Doctor Ids must not be the same");
        User patient = userRepository.findById(labTestRequestDto.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id " + labTestRequestDto.getPatientId()));
        User doctor = userRepository.findById(labTestRequestDto.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id " + labTestRequestDto.getDoctorId()));
        Appointment appointment = appointmentRepository.findById(labTestRequestDto.getAppointmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Appointment Not Found with id: " + labTestRequestDto.getAppointmentId()));
        LabTest labTest = modelMapper.map(labTestRequestDto, LabTest.class);
        labTest.setPatient(patient);
        labTest.setDoctor(doctor);
        labTest.setAppointment(appointment);
        // report generation
        labTestRepository.save(labTest);
        LabTestResponseDto labTestResponseDto = modelMapper.map(labTest, LabTestResponseDto.class);
        labTestResponseDto.setPatientId(patient.getId());
        labTestResponseDto.setDoctorId(doctor.getId());
        labTestResponseDto.setAppointmentId(appointment.getId());
        return labTestResponseDto;
    }

    public LabTestResponseDto getLabTestById(Long id) {
        LabTest labTest = labTestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lab Test Not Found with id: " + id));
        LabTestResponseDto labTestResponseDto = modelMapper.map(labTest, LabTestResponseDto.class);
        labTestResponseDto.setPatientId(labTest.getPatient().getId());
        labTestResponseDto.setDoctorId(labTest.getDoctor().getId());
        labTestResponseDto.setAppointmentId(labTest.getAppointment().getId());
        return labTestResponseDto;
    }

    public List<LabTestResponseDto> getPatientLabTests(Long id) {
        return labTestRepository
                .findByPatientId(id)
                .stream()
                .map(labTest -> {
                    LabTestResponseDto labTestResponseDto = modelMapper.map(labTest, LabTestResponseDto.class);
                    labTestResponseDto.setPatientId(labTest.getPatient().getId());
                    labTestResponseDto.setDoctorId(labTest.getDoctor().getId());
                    labTestResponseDto.setAppointmentId(labTest.getAppointment().getId());
                    return labTestResponseDto;
                }).toList();
    }

    public List<LabTestResponseDto> getDoctorLabTests(Long id) {
        return labTestRepository
                .findByDoctorId(id)
                .stream()
                .map(labTest -> {
                    LabTestResponseDto labTestResponseDto = modelMapper.map(labTest, LabTestResponseDto.class);
                    labTestResponseDto.setPatientId(labTest.getPatient().getId());
                    labTestResponseDto.setDoctorId(labTest.getDoctor().getId());
                    labTestResponseDto.setAppointmentId(labTest.getAppointment().getId());
                    return labTestResponseDto;
                }).toList();
    }
}
