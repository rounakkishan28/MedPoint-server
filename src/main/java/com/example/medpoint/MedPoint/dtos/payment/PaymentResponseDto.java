package com.example.medpoint.MedPoint.dtos.payment;

import com.example.medpoint.MedPoint.entities.enums.PaymentMethod;
import com.example.medpoint.MedPoint.entities.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentResponseDto {

    private Long id;
    private String fullName;
    private Long appointmentId;
    private Long labTestId;
    private Double amount;
    private PaymentStatus status;
    private PaymentMethod method;
    private String transactionId;
    private LocalDateTime createdAt;
}
