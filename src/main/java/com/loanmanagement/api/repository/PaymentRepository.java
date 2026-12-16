package com.loanmanagement.api.repository;

import com.loanmanagement.api.dto.PaymentResponse;

import java.util.List;

public interface PaymentRepository {

    // GET METHODS ===== //
    List<PaymentResponse> getAllPayments();
    PaymentResponse getPaymentById(Integer paymentId);

    // POST METHODS ===== //
    Integer insertPayment(PaymentResponse paymentResponse);

    // PUT METHODS ===== //
    Integer updatePayment(PaymentResponse paymentResponse, Integer paymentId);

    // PATCH METHODS ===== //
    Integer patchPayment(PaymentResponse paymentResponse, Integer paymentId);

    // DELETE METHODS ===== //
    Integer deletePayment(Integer paymentId);
}
