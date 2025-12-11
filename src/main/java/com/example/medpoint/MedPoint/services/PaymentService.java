package com.example.medpoint.MedPoint.services;

import com.example.medpoint.MedPoint.dtos.payment.PaymentRequestDto;
import com.example.medpoint.MedPoint.dtos.payment.PaymentResponseDto;
import com.example.medpoint.MedPoint.entities.Appointment;
import com.example.medpoint.MedPoint.entities.LabTest;
import com.example.medpoint.MedPoint.entities.Payment;
import com.example.medpoint.MedPoint.entities.enums.AppointmentStatus;
import com.example.medpoint.MedPoint.entities.enums.PaymentStatus;
import com.example.medpoint.MedPoint.exceptions.ResourceAlreadyExistsException;
import com.example.medpoint.MedPoint.exceptions.ResourceNotFoundException;
import com.example.medpoint.MedPoint.repositories.AppointmentRepository;
import com.example.medpoint.MedPoint.repositories.LabTestRepository;
import com.example.medpoint.MedPoint.repositories.PaymentRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentService {

    private ModelMapper modelMapper;
    private final PaymentRepository paymentRepository;
    private final AppointmentRepository appointmentRepository;
    private final LabTestRepository labTestRepository;

    public PaymentResponseDto processPayment(PaymentRequestDto paymentRequestDto) {
        Payment payment = modelMapper.map(paymentRequestDto, Payment.class);
        if(paymentRequestDto.getAppointmentId() != null) {
            if (paymentRepository.findByAppointmentId(paymentRequestDto.getAppointmentId()) != null) {
                throw new ResourceAlreadyExistsException("Payment for Appointment with id: " + paymentRequestDto.getAppointmentId() + " already done");
            }
            Appointment appointment = appointmentRepository.findById(paymentRequestDto.getAppointmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + paymentRequestDto.getAppointmentId()));
            appointment.setStatus(AppointmentStatus.COMPLETED);
            appointmentRepository.save(appointment);
            payment.setAppointment(appointment);
        } else if (paymentRequestDto.getLabTestId() != null) {
            if (paymentRepository.findByLabTestId(paymentRequestDto.getLabTestId()) != null) {
                throw new ResourceAlreadyExistsException("Payment for Lab Test with id: " + paymentRequestDto.getLabTestId() + " already done");
            }
            LabTest labTest = labTestRepository.findById(paymentRequestDto.getLabTestId())
                    .orElseThrow(() -> new ResourceNotFoundException("LabTest not found with id: " + paymentRequestDto.getLabTestId()));
            labTest.setPaymentDone(true);
            labTestRepository.save(labTest);
            payment.setLabTest(labTest);
        }
        payment.setStatus(PaymentStatus.COMPLETED);
        payment.setTransactionId("TXN" + UUID.randomUUID());
        paymentRepository.save(payment);
        PaymentResponseDto paymentResponseDto = modelMapper.map(payment, PaymentResponseDto.class);
        if(paymentRequestDto.getAppointmentId() != null) paymentResponseDto.setAppointmentId(paymentRequestDto.getAppointmentId());
        else if (paymentRequestDto.getLabTestId() != null) paymentResponseDto.setLabTestId(paymentRequestDto.getLabTestId());
        else throw new ResourceNotFoundException("Payment can't be done without any reason");
        return paymentResponseDto;
    }

    public PaymentResponseDto getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
        PaymentResponseDto paymentResponseDto = modelMapper.map(payment, PaymentResponseDto.class);
        if (payment.getAppointment() != null) paymentResponseDto.setAppointmentId(payment.getAppointment().getId());
        else if (payment.getLabTest() != null) paymentResponseDto.setLabTestId(payment.getLabTest().getId());
        return paymentResponseDto;
    }

    public PaymentResponseDto getPaymentByTransactionId(String transactionId) {
        Payment payment = paymentRepository.findByTransactionId(transactionId);
        PaymentResponseDto paymentResponseDto = modelMapper.map(payment, PaymentResponseDto.class);
        if (payment.getAppointment() != null) paymentResponseDto.setAppointmentId(payment.getAppointment().getId());
        else if (payment.getLabTest() != null) paymentResponseDto.setLabTestId(payment.getLabTest().getId());
        return paymentResponseDto;
    }

    public PaymentResponseDto getPaymentByAppointmentId(Long appointmentId) {
        Payment payment = paymentRepository.findByAppointmentId(appointmentId);
        PaymentResponseDto paymentResponseDto = modelMapper.map(payment, PaymentResponseDto.class);
        if (payment.getAppointment() != null) paymentResponseDto.setAppointmentId(payment.getAppointment().getId());
        else if (payment.getLabTest() != null) paymentResponseDto.setLabTestId(payment.getLabTest().getId());
        return paymentResponseDto;
    }

    public PaymentResponseDto getPaymentByLabTestId(Long labTestId) {
        Payment payment = paymentRepository.findByLabTestId(labTestId);
        PaymentResponseDto paymentResponseDto = modelMapper.map(payment, PaymentResponseDto.class);
        if (payment.getAppointment() != null) paymentResponseDto.setAppointmentId(payment.getAppointment().getId());
        else if (payment.getLabTest() != null) paymentResponseDto.setLabTestId(payment.getLabTest().getId());
        return paymentResponseDto;
    }

    public PaymentResponseDto updatePaymentStatus(Long id, PaymentStatus paymentStatus) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
        payment.setStatus(paymentStatus);
        paymentRepository.save(payment);
        PaymentResponseDto paymentResponseDto = modelMapper.map(payment, PaymentResponseDto.class);
        if (payment.getAppointment() != null) paymentResponseDto.setAppointmentId(payment.getAppointment().getId());
        else if (payment.getLabTest() != null) paymentResponseDto.setLabTestId(payment.getLabTest().getId());
        return paymentResponseDto;
    }
}
