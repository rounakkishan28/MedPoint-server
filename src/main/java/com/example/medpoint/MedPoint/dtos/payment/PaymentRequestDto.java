package com.example.medpoint.MedPoint.dtos.payment;

import com.example.medpoint.MedPoint.entities.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequestDto {

    private String fullName;
    private Long appointmentId;
    private Long labTestId;
    private Double amount;
    private PaymentMethod method;
}
