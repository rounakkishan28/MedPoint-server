package com.example.medpoint.MedPoint.dtos.user;

import com.example.medpoint.MedPoint.entities.enums.BloodGroup;
import com.example.medpoint.MedPoint.entities.enums.Gender;
import jakarta.validation.constraints.*;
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
public class UserRegistrationDto {

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid Email")
    private String email;

    @NotBlank(message = "FullName is required")
    private String fullName;

    @NotBlank(message = "Username is required")
    @Size(min = 8, message = "Password must have at least 8 characters")
    private String password;

    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    private String phoneNumber;

    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @NotNull(message = "Gender is required")
    private Gender gender;

    @NotNull(message = "Blood group is required")
    private BloodGroup bloodGroup;

    private List<String> allergies;

    @NotBlank(message = "Emergency Contact name is required")
    private String emergencyContactName;

    @NotBlank(message = "Emergency Contact phone is required")
    private String emergencyContactPhone;

    private String street;
    private String city;
    private String state;
    private String zip;
    private String country;
}
