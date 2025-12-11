package com.example.medpoint.MedPoint.dtos.user;

import com.example.medpoint.MedPoint.entities.enums.BloodGroup;
import com.example.medpoint.MedPoint.entities.enums.Gender;
import com.example.medpoint.MedPoint.entities.enums.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {

    private Long id;
    private String email;
    private String fullName;
    private String avatarUrl;
    private String phoneNumber;
    private String refreshToken;
    private LocalDate dateOfBirth;
    private Gender gender;
    private BloodGroup bloodGroup;
    private List<String> allergies;
    private String emergencyContactName;
    private String emergencyContactPhone;
    private UserStatus userStatus;
    private String street;
    private String city;
    private String state;
    private String zip;
    private String country;
    private Boolean isDoctor;
    private String licenseNumber;
    private String specialization;
    private String qualification;
    private Integer experienceYears;
    private Double consultationFee;
    private Boolean isAdmin;
    private String adminCode;
}
