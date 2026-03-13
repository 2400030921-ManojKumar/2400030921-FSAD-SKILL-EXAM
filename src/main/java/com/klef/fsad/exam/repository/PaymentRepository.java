package com.klef.fsad.exam.repository;
import com.klef.fsad.exam.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Integer>
{

}