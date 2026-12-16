package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.PaymentResponse;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// MAIN INTERFACE ===== //
public interface PaymentService {

    // GET METHODS ===== //
    List<PaymentResponse> getAllPayments();
    PaymentResponse getPaymentById(Integer paymentId);

    // POST METHODS ===== //
    PaymentResponse insertPayment(PaymentResponse paymentResponse);

    // PUT METHODS ===== //
    PaymentResponse updatePayment(PaymentResponse paymentResponse, Integer paymentId);

    // PATCH METHODS ===== //
    PaymentResponse patchPayment(PaymentResponse paymentResponse, Integer paymentId);

    // DELETE METHODS ===== //
    void deletePayment(Integer paymentId);
}
