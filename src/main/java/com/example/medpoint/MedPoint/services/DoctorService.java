package com.example.medpoint.MedPoint.services;

import com.example.medpoint.MedPoint.dtos.doctor.DoctorSearchDto;
import com.example.medpoint.MedPoint.dtos.doctor.DoctorUpdateDto;
import com.example.medpoint.MedPoint.dtos.doctor.DoctorUpgradationDto;
import com.example.medpoint.MedPoint.dtos.user.UserResponseDto;
import com.example.medpoint.MedPoint.entities.User;
import com.example.medpoint.MedPoint.exceptions.ResourceNotFoundException;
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
public class DoctorService {

    private ModelMapper modelMapper;
    private final UserRepository userRepository;

    public UserResponseDto upgradeToDoctor(Long id, DoctorUpgradationDto doctorUpgradationDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
        if(doctorUpgradationDto.getLicenseNumber()!=null) {
            user.setLicenseNumber(doctorUpgradationDto.getLicenseNumber());
        }
        return getUserResponseDto(user, doctorUpgradationDto.getSpecialization(), doctorUpgradationDto.getQualification(), doctorUpgradationDto.getExperienceYears(), doctorUpgradationDto.getConsultationFee());
    }

    public UserResponseDto updateDoctor(Long id, DoctorUpdateDto doctorUpdateDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
        return getUserResponseDto(user, doctorUpdateDto.getSpecialization(), doctorUpdateDto.getQualification(), doctorUpdateDto.getExperienceYears(), doctorUpdateDto.getConsultationFee());
    }

    public List<UserResponseDto> searchDoctors(DoctorSearchDto doctorSearchDto) {
        return userRepository
                .searchDoctors(doctorSearchDto)
                .stream()
                .map(user -> modelMapper.map(user, UserResponseDto.class))
                .toList();
    }

    private UserResponseDto getUserResponseDto(User user, String specialization, String qualification, Integer experienceYears, Double consultationFee) {
        if(specialization !=null) user.setSpecialization(specialization);
        if(qualification !=null) user.setQualification(qualification);
        if(experienceYears !=null) user.setExperienceYears(experienceYears);
        if(consultationFee !=null) user.setConsultationFee(consultationFee);
        return modelMapper.map(userRepository.save(user), UserResponseDto.class);
    }
}
