package com.example.medpoint.MedPoint.repositories;

import com.example.medpoint.MedPoint.dtos.doctor.DoctorSearchDto;
import com.example.medpoint.MedPoint.entities.User;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserRepository extends JpaRepository<User,Long> {

    Boolean existsByEmail(String email);
    User findByEmail(String email);

    User findByResetPasswordToken(@NotBlank(message = "Reset token is required") String token);

    @Query("""
        SELECT DISTINCT u FROM User u
        LEFT JOIN DoctorSchedule ds ON ds.doctor = u
        WHERE u.isDoctor = true
          AND (:#{#dto.specialization} IS NULL 
               OR LOWER(u.specialization) LIKE LOWER(CONCAT('%', :#{#dto.specialization}, '%')))
          AND (:#{#dto.date} IS NULL 
               OR ds.dayOfWeek = FUNCTION('DAY_OF_WEEK', :#{#dto.date}))
    """)
    List<User> searchDoctors(@Param("dto") DoctorSearchDto dto);

    Long countByIsDoctorTrue();
    Long countByIsDoctorFalse();
}
