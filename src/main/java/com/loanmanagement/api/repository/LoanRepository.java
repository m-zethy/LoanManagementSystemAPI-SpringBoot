package com.loanmanagement.api.repository;

import com.loanmanagement.api.dto.LoanResponse;

import java.util.List;

public interface LoanRepository {

    // GET METHODS ===== //
    List<LoanResponse> getAllLoans();
    LoanResponse getLoanById(Integer loanId);

    // POST METHODS ===== //
    Integer insertLoan(LoanResponse loanResponse);

    // PUT METHODS ===== //
    Integer updateLoan(LoanResponse loanResponse, Integer loanId);

    // PATCH METHODS ===== //
    Integer patchLoan(LoanResponse loanResponse, Integer loanId);

    // DELETE METHODS ===== //
    Integer deleteLoan(Integer loanId);
}
