package com.example.medpoint.MedPoint.services;

import com.example.medpoint.MedPoint.dtos.doctorSchedule.DoctorScheduleRequestDto;
import com.example.medpoint.MedPoint.dtos.doctorSchedule.DoctorScheduleResponseDto;
import com.example.medpoint.MedPoint.entities.DoctorSchedule;
import com.example.medpoint.MedPoint.entities.User;
import com.example.medpoint.MedPoint.exceptions.ResourceNotFoundException;
import com.example.medpoint.MedPoint.repositories.DoctorScheduleRepository;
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
public class DoctorScheduleService {

    private ModelMapper modelMapper;
    private final UserRepository userRepository;
    private final DoctorScheduleRepository doctorScheduleRepository;

    public DoctorScheduleResponseDto addDoctorSchedule(DoctorScheduleRequestDto doctorScheduleRequestDto) {
        User doctor = userRepository.findById(doctorScheduleRequestDto.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + doctorScheduleRequestDto.getDoctorId()));
        // check is slot available
        DoctorSchedule doctorSchedule = modelMapper.map(doctorScheduleRequestDto, DoctorSchedule.class);
        doctorSchedule.setDoctor(doctor);
        doctorScheduleRepository.save(doctorSchedule);
        DoctorScheduleResponseDto doctorScheduleResponseDto = modelMapper.map(doctorSchedule, DoctorScheduleResponseDto.class);
        doctorScheduleResponseDto.setDoctorId(doctor.getId());
        return doctorScheduleResponseDto;
    }

    public List<DoctorScheduleResponseDto> getDoctorSchedules(Long doctorId) {
        return doctorScheduleRepository
                .findByDoctorId(doctorId)
                .stream()
                .map(doctorSchedule -> {
                    DoctorScheduleResponseDto doctorScheduleResponseDto = modelMapper.map(doctorSchedule, DoctorScheduleResponseDto.class);
                    doctorScheduleResponseDto.setDoctorId(doctorSchedule.getDoctor().getId());
                    return doctorScheduleResponseDto;
                })
                .toList();
    }

    public DoctorScheduleResponseDto updateSchedule(Long id, DoctorScheduleRequestDto doctorScheduleRequestDto) {
        User user = userRepository.findById(doctorScheduleRequestDto.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + doctorScheduleRequestDto.getDoctorId()));
        DoctorSchedule doctorScheduleUpdate = modelMapper.map(doctorScheduleRequestDto, DoctorSchedule.class);
        doctorScheduleUpdate.setDoctor(user);
        doctorScheduleUpdate.setId(id);
        doctorScheduleRepository.save(doctorScheduleUpdate);
        DoctorScheduleResponseDto doctorScheduleResponseDto = modelMapper.map(doctorScheduleUpdate, DoctorScheduleResponseDto.class);
        doctorScheduleResponseDto.setDoctorId(doctorScheduleUpdate.getDoctor().getId());
        return doctorScheduleResponseDto;
    }

    public void removeDoctorSchedule(Long id) {
        if (!doctorScheduleRepository.existsById(id)) {
            throw new ResourceNotFoundException("DoctorSchedule not found with id: " + id);
        }
        doctorScheduleRepository.deleteById(id);
    }
}
