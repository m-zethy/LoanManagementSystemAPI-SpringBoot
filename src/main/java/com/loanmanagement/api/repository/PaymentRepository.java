package com.loanmanagement.api.repository;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.*;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;
import java.math.BigDecimal;


// MAIN INTERFACE ===== //
public interface PaymentRepository {

    // GET METHODS ===== //
    List<PaymentResponse> getAllPayments();
    PaymentResponse getPaymentById(Integer paymentId);

    // POST METHODS ===== //
    Integer insertPayment(PaymentPostRequest paymentRequest);

    // PUT METHODS ===== //
    Integer updatePayment(PaymentPutRequest paymentRequest, Integer paymentId);

    // PATCH METHODS ===== //
    Integer patchPayment(PaymentPatchRequest paymentRequest, Integer paymentId);

    // DELETE METHODS ===== //
    Integer deletePayment(Integer paymentId);

    // OTHER METHODS ===== //
    BigDecimal getPaymentSumByLoan(Integer loanId);
}
