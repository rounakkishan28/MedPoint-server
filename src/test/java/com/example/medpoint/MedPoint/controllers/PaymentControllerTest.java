package com.example.medpoint.MedPoint.controllers;

import com.example.medpoint.MedPoint.advices.ApiResponse;
import com.example.medpoint.MedPoint.dtos.payment.PaymentRequestDto;
import com.example.medpoint.MedPoint.dtos.payment.PaymentResponseDto;
import com.example.medpoint.MedPoint.entities.enums.PaymentMethod;
import com.example.medpoint.MedPoint.entities.enums.PaymentStatus;
import com.example.medpoint.MedPoint.services.PaymentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PaymentControllerTest {

    @Mock
    private PaymentService paymentService;

    @InjectMocks
    private PaymentController paymentController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createPayment_ShouldReturnPaymentResponse() {
        PaymentRequestDto requestDto = new PaymentRequestDto("John Doe", 1L, 2L, 100.0, PaymentMethod.CASH);
        PaymentResponseDto responseDto = PaymentResponseDto.builder()
                .id(1L)
                .fullName("John Doe")
                .appointmentId(1L)
                .labTestId(2L)
                .amount(100.0)
                .status(PaymentStatus.PENDING)
                .method(PaymentMethod.CASH)
                .transactionId("TXN123")
                .createdAt(LocalDateTime.now())
                .build();

        when(paymentService.processPayment(requestDto)).thenReturn(responseDto);

        ResponseEntity<ApiResponse<PaymentResponseDto>> response = paymentController.createPayment(requestDto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody().getSuccess());
        assertEquals("Payment Done Successfully", response.getBody().getMessage());
        assertEquals(responseDto, response.getBody().getData());

        verify(paymentService, times(1)).processPayment(requestDto);
    }

    @Test
    void getPaymentById_ShouldReturnPayment() {
        Long id = 1L;
        PaymentResponseDto responseDto = PaymentResponseDto.builder().id(id).fullName("John Doe").build();
        when(paymentService.getPaymentById(id)).thenReturn(responseDto);

        ResponseEntity<ApiResponse<PaymentResponseDto>> response = paymentController.getPaymentById(id);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody().getSuccess());
        assertEquals("Payment Fetched Successfully", response.getBody().getMessage());
        assertEquals(responseDto, response.getBody().getData());

        verify(paymentService, times(1)).getPaymentById(id);
    }

    @Test
    void getPaymentByTxnId_ShouldReturnPayment() {
        String txnId = "TXN123";
        PaymentResponseDto responseDto = PaymentResponseDto.builder().transactionId(txnId).build();
        when(paymentService.getPaymentByTransactionId(txnId)).thenReturn(responseDto);

        ResponseEntity<ApiResponse<PaymentResponseDto>> response = paymentController.getPaymentByTxnId(txnId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody().getSuccess());
        assertEquals("Payment Fetched Successfully", response.getBody().getMessage());
        assertEquals(responseDto, response.getBody().getData());

        verify(paymentService, times(1)).getPaymentByTransactionId(txnId);
    }

    @Test
    void getPaymentByAppointmentId_ShouldReturnPayment() {
        Long appointmentId = 1L;
        PaymentResponseDto responseDto = PaymentResponseDto.builder().appointmentId(appointmentId).build();
        when(paymentService.getPaymentByAppointmentId(appointmentId)).thenReturn(responseDto);

        ResponseEntity<ApiResponse<PaymentResponseDto>> response = paymentController.getPaymentByAppointmentId(appointmentId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody().getSuccess());
        assertEquals("Payment Fetched Successfully", response.getBody().getMessage());
        assertEquals(responseDto, response.getBody().getData());

        verify(paymentService, times(1)).getPaymentByAppointmentId(appointmentId);
    }

    @Test
    void getPaymentByLabTestId_ShouldReturnPayment() {
        Long labTestId = 2L;
        PaymentResponseDto responseDto = PaymentResponseDto.builder().labTestId(labTestId).build();
        when(paymentService.getPaymentByLabTestId(labTestId)).thenReturn(responseDto);

        ResponseEntity<ApiResponse<PaymentResponseDto>> response = paymentController.getPaymentByLabTestId(labTestId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody().getSuccess());
        assertEquals("Payment Fetched Successfully", response.getBody().getMessage());
        assertEquals(responseDto, response.getBody().getData());

        verify(paymentService, times(1)).getPaymentByLabTestId(labTestId);
    }

    @Test
    void updatePaymentStatus_ShouldReturnUpdatedPayment() {
        Long id = 1L;
        PaymentStatus newStatus = PaymentStatus.COMPLETED;
        PaymentResponseDto responseDto = PaymentResponseDto.builder().id(id).status(newStatus).build();

        when(paymentService.updatePaymentStatus(id, newStatus)).thenReturn(responseDto);

        ResponseEntity<ApiResponse<PaymentResponseDto>> response = paymentController.updatePaymentStatus(id, newStatus);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(true, response.getBody().getSuccess());
        assertEquals("Payment Status Updated Successfully", response.getBody().getMessage());
        assertEquals(responseDto, response.getBody().getData());

        verify(paymentService, times(1)).updatePaymentStatus(id, newStatus);
    }
}
