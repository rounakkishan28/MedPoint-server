package com.example.medpoint.MedPoint.entities;

import com.example.medpoint.MedPoint.entities.enums.BloodGroup;
import com.example.medpoint.MedPoint.entities.enums.UserStatus;
import com.example.medpoint.MedPoint.entities.enums.Gender;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String password;

    private String avatarUrl;

    @Column(nullable = false)
    private String phoneNumber;

    private String refreshToken;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    private BloodGroup bloodGroup;

    private List<String> allergies;

    private String emergencyContactName;

    private String emergencyContactPhone;

    @Enumerated(EnumType.STRING)
    private UserStatus status = UserStatus.ACTIVE;

    // address
    private String street;
    @Column(length = 100)
    private String city;
    @Column(length = 100)
    private String state;
    @Column(length = 20)
    private String zip;
    @Column(length = 100)
    private String country;

    @Builder.Default
    private Boolean isDoctor = false;

    @Column(unique = true)
    private String licenseNumber;

    private String specialization;

    @Column(length = 1000)
    private String qualification;

    private Integer experienceYears;

    private Double consultationFee;

    @Builder.Default
    private Boolean isAdmin = false;

    private String resetPasswordToken;

    private LocalDateTime resetPasswordTokenExpiry;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
