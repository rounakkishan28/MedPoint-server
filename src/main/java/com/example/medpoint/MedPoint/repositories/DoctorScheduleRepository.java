package com.example.medpoint.MedPoint.repositories;

import com.example.medpoint.MedPoint.entities.DoctorSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorScheduleRepository extends JpaRepository<DoctorSchedule,Long> {

    List<DoctorSchedule> findByDoctorId(Long id);
}
