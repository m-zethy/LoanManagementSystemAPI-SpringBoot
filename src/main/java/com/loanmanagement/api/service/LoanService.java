package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.LoanResponse;


// IMPORT  JAVA LIBRARY ===== //
import java.util.List;


// MAIN CLASS ===== //
public interface LoanService {

    // GET METHODS ===== //
    List<LoanResponse> getAllLoans();
    LoanResponse getLoanById(Integer loanId);

    // POST METHODS ===== //
    LoanResponse insertLoan(LoanResponse loanResponse);

    // PUT METHODS ===== //
    LoanResponse updateLoan(LoanResponse loanResponse, Integer loanId);

    // PATCH METHODS ===== //
    LoanResponse patchLoan(LoanResponse loanResponse, Integer loanId);

    // DELETE METHODS ===== //
    void deleteLoan(Integer loanId);
}
