package com.klef.fsad.exam.service;
import com.klef.fsad.exam.model.Payment;
import com.klef.fsad.exam.repository.PaymentRepository;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService
{
    @Autowired
    private PaymentRepository paymentRepository;

    public Payment addPayment(Payment payment)
    {
        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments()
    {
        return paymentRepository.findAll();
    }
}