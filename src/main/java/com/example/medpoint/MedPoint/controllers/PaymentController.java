package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.advices.ApiResponse;
import com.example.medpoint.MedPoint.dtos.payment.PaymentRequestDto;
import com.example.medpoint.MedPoint.dtos.payment.PaymentResponseDto;
import com.example.medpoint.MedPoint.entities.enums.PaymentStatus;
import com.example.medpoint.MedPoint.services.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<ApiResponse<PaymentResponseDto>> createPayment(@RequestBody PaymentRequestDto paymentRequestDto) {
        PaymentResponseDto paymentResponseDto = paymentService.processPayment(paymentRequestDto);
        ApiResponse<PaymentResponseDto> apiResponse = new ApiResponse<>(true, "Payment Done Successfully", paymentResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PaymentResponseDto>> getPaymentById(@PathVariable Long id) {
        PaymentResponseDto paymentResponseDto = paymentService.getPaymentById(id);
        ApiResponse<PaymentResponseDto> apiResponse = new ApiResponse<>(true, "Payment Fetched Successfully", paymentResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @GetMapping("/txnId/{transactionId}")
    public ResponseEntity<ApiResponse<PaymentResponseDto>> getPaymentByTxnId(@PathVariable String transactionId) {
        PaymentResponseDto paymentResponseDto = paymentService.getPaymentByTransactionId(transactionId);
        ApiResponse<PaymentResponseDto> apiResponse = new ApiResponse<>(true, "Payment Fetched Successfully", paymentResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<ApiResponse<PaymentResponseDto>> getPaymentByAppointmentId(@PathVariable Long appointmentId) {
        PaymentResponseDto paymentResponseDto = paymentService.getPaymentByAppointmentId(appointmentId);
        ApiResponse<PaymentResponseDto> apiResponse = new ApiResponse<>(true, "Payment Fetched Successfully", paymentResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @GetMapping("/lab-test/{labTestId}")
    public ResponseEntity<ApiResponse<PaymentResponseDto>> getPaymentByLabTestId(@PathVariable Long labTestId) {
        PaymentResponseDto paymentResponseDto = paymentService.getPaymentByLabTestId(labTestId);
        ApiResponse<PaymentResponseDto> apiResponse = new ApiResponse<>(true, "Payment Fetched Successfully", paymentResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<PaymentResponseDto>> updatePaymentStatus(@PathVariable Long id, @RequestBody PaymentStatus status) {
        PaymentResponseDto paymentResponseDto = paymentService.updatePaymentStatus(id, status);
        ApiResponse<PaymentResponseDto> apiResponse = new ApiResponse<>(true, "Payment Status Updated Successfully", paymentResponseDto);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
}
