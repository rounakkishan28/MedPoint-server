package com.example.medpoint.MedPoint.repositories;

import com.example.medpoint.MedPoint.entities.Payment;
import com.example.medpoint.MedPoint.entities.enums.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PaymentRepository extends JpaRepository<Payment,Long> {

    Payment findByAppointmentId(Long userId);

    Payment findByLabTestId(Long labTestId);

    Payment findByTransactionId(String transactionId);

    @Query("""
       SELECT COALESCE(SUM(p.amount), 0)
       FROM Payment p
       WHERE p.status = :status
       AND (
             p.appointment.doctor.id = :doctorId
             OR p.labTest.appointment.doctor.id = :doctorId
       )
       """)
    Double getTotalEarningsByDoctor(@Param("doctorId") Long doctorId, PaymentStatus status);

    @Query("SELECT COALESCE(SUM(p.amount), 0) FROM Payment p WHERE p.status = :status")
    Double getTotalRevenue(PaymentStatus status);
}
