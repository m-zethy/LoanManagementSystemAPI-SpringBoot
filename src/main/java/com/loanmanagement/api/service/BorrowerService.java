package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.BorrowerPostRequest;
import com.loanmanagement.api.dto.BorrowerPutRequest;
import com.loanmanagement.api.dto.BorrowerPatchRequest;
import com.loanmanagement.api.dto.BorrowerResponse;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// MAIN INTERFACE ===== //
public interface BorrowerService {

    // GET METHODS ===== //
    List<BorrowerResponse> getAllBorrowers();
    BorrowerResponse getBorrowerById(Integer borrowerId);

    // POST METHODS ===== //
    BorrowerResponse insertBorrower(BorrowerPostRequest borrowerRequest);

    // PUT METHODS ===== //
    BorrowerResponse updateBorrower(BorrowerPutRequest borrowerRequest, Integer borrowerId);

    // PATCH METHODS ===== //
    BorrowerResponse patchBorrower(BorrowerPatchRequest borrowerRequest, Integer borrowerId);

    // DELETE METHODS ===== //
    void deleteBorrower(Integer borrowerId);
}
