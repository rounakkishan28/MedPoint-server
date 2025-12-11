package com.example.medpoint.MedPoint.repositories;

import com.example.medpoint.MedPoint.entities.LabTest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabTestRepository extends JpaRepository<LabTest,Long> {

    List<LabTest> findByPatientId(Long id);

    List<LabTest> findByDoctorId(Long id);

    Long countByAppointmentDoctorId(Long doctorId);
}
