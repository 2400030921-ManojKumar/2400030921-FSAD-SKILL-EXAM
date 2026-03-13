package com.klef.fsad.exam.controller;
import com.klef.fsad.exam.model.Payment;
import com.klef.fsad.exam.service.PaymentService;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController
{
    @Autowired
    private PaymentService paymentService;
    @PostMapping("/add")
    public Payment addPayment(@RequestBody Payment payment)
    {
        return paymentService.addPayment(payment);
    }
    @GetMapping("/viewall")
    public List<Payment> getAllPayments()
    {
        return paymentService.getAllPayments();
    }
}