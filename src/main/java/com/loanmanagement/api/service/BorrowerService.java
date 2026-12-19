package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.*;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// MAIN INTERFACE ===== //
public interface BorrowerService {

    // GET METHODS ===== //
    List<BorrowerResponse> getAllBorrowers();
    BorrowerResponse getBorrowerById(Integer borrowerId);
    List<LoanResponse> getAllLoansByBorrower(Integer borrowerId);
    LoanResponse getLoanByBorrower(Integer borrowerId, Integer loanId);
    List<PaymentResponse> getAllPaymentsByBorrower(Integer borrowerId);
    PaymentResponse getPaymentByBorrower(Integer borrowerId, Integer paymentId);

    // POST METHODS ===== //
    BorrowerResponse insertBorrower(BorrowerPostRequest borrowerRequest);

    // PUT METHODS ===== //
    BorrowerResponse updateBorrower(BorrowerPutRequest borrowerRequest, Integer borrowerId);

    // PATCH METHODS ===== //
    BorrowerResponse patchBorrower(BorrowerPatchRequest borrowerRequest, Integer borrowerId);

    // DELETE METHODS ===== //
    void deleteBorrower(Integer borrowerId);
}
