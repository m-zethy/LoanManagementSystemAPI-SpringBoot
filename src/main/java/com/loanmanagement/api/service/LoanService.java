package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.*;


// IMPORT  JAVA LIBRARY ===== //
import java.util.List;


// MAIN CLASS ===== //
public interface LoanService {

    // GET METHODS ===== //
    List<LoanResponse> getAllLoans();
    LoanResponse getLoanById(Integer loanId);
    List<PaymentResponse> getAllPaymentsByLoan(Integer loanId);
    PaymentResponse getPaymentByLoan(Integer loanId, Integer paymentId);

    // POST METHODS ===== //
    LoanResponse insertLoan(LoanPostRequest loanRequest);

    // PUT METHODS ===== //
    LoanResponse updateLoan(LoanPutRequest loanRequest, Integer loanId);

    // PATCH METHODS ===== //
    LoanResponse patchLoan(LoanPatchRequest loanRequest, Integer loanId);

    // DELETE METHODS ===== //
    void deleteLoan(Integer loanId);
}
