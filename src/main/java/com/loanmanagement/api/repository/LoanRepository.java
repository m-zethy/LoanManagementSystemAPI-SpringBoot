package com.loanmanagement.api.repository;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.LoanPostRequest;
import com.loanmanagement.api.dto.LoanPutRequest;
import com.loanmanagement.api.dto.LoanPatchRequest;
import com.loanmanagement.api.dto.LoanResponse;
import com.loanmanagement.api.dto.PaymentResponse;

import java.util.List;

public interface LoanRepository {

    // GET METHODS ===== //
    List<LoanResponse> getAllLoans();
    LoanResponse getLoanById(Integer loanId);
    List<PaymentResponse> getAllPaymentsByLoan(Integer loanId);
    PaymentResponse getPaymentByLoan(Integer loanId, Integer paymentId);

    // POST METHODS ===== //
    Integer insertLoan(LoanPostRequest loanRequest);

    // PUT METHODS ===== //
    Integer updateLoan(LoanPutRequest loanRequest, Integer loanId);

    // PATCH METHODS ===== //
    Integer patchLoan(LoanPatchRequest loanRequest, Integer loanId);

    // DELETE METHODS ===== //
    Integer deleteLoan(Integer loanId);

    // CUSTOMIZED METHODS ===== //
}
