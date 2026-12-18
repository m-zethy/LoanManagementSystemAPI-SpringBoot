package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.*;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// MAIN INTERFACE ===== //
public interface PaymentService {

    // GET METHODS ===== //
    List<PaymentResponse> getAllPayments();
    PaymentResponse getPaymentById(Integer paymentId);

    // POST METHODS ===== //
    PaymentResponse insertPayment(PaymentPostRequest paymentRequest);

    // PUT METHODS ===== //
    PaymentResponse updatePayment(PaymentPutRequest paymentRequest, Integer paymentId);

    // PATCH METHODS ===== //
    PaymentResponse patchPayment(PaymentPatchRequest paymentRequest, Integer paymentId);

    // DELETE METHODS ===== //
    void deletePayment(Integer paymentId);
}
