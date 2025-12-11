package com.example.medpoint.MedPoint.dtos.user;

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
public class UserUpdateDto {

    private String fullName;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private List<String> allergies;
    private String emergencyContactName;
    private String emergencyContactPhone;
    private String street;
    private String city;
    private String state;
    private String zip;
    private String country;
}
