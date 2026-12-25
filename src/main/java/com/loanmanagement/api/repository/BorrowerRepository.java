package com.loanmanagement.api.repository;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.BorrowerPostRequest;
import com.loanmanagement.api.dto.BorrowerPutRequest;
import com.loanmanagement.api.dto.BorrowerPatchRequest;
import com.loanmanagement.api.dto.BorrowerResponse;
import com.loanmanagement.api.dto.LoanResponse;
import com.loanmanagement.api.dto.PaymentResponse;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// MAIN CLASS ===== //
public interface BorrowerRepository {

    // GET METHODS ===== //
    List<BorrowerResponse> getAllBorrowers();
    BorrowerResponse getBorrowerById(Integer borrowerId);
    List<LoanResponse> getAllLoansByBorrower(Integer borrowerId);
    LoanResponse getLoanByBorrower(Integer borrowerId, Integer loanId);
    List<PaymentResponse> getAllPaymentsByBorrower(Integer borrowerId);
    PaymentResponse getPaymentByBorrower(Integer borrowerId, Integer paymentId);

    // POST METHODS ===== //
    Integer insertBorrower(BorrowerPostRequest borrowerRequest);

    // PUT METHODS ===== //
    Integer updateBorrower(BorrowerPutRequest borrowerRequest, Integer borrowerId);

    // PATCH METHODS ===== //
    Integer patchBorrower(BorrowerPatchRequest borrowerRequest, Integer borrowerId);

    // DELETE METHODS ===== //
    Integer deleteBorrower(Integer borrowerId);

    // CUSTOMIZED METHODS ===== //
    String getBorrowerStatusById(Integer borrowerId);

    // OTHER METHODS ===== // Note: Use @Transactional for "commit" and "rollback" features.
    //Integer insertChangeSet(Integer borrowerID, String modifier);
    //Integer insertAuditLog(BorrowerPatchRequest borrowerRequest, Integer changeSetID);
}
