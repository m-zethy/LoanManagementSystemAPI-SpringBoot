package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.BorrowerResponse;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// MAIN INTERFACE ===== //
public interface BorrowerService {

    // GET METHODS ===== //
    List<BorrowerResponse> getAllBorrowers();
    BorrowerResponse getBorrowerById(Integer borrowerId);

    // POST METHODS ===== //
    BorrowerResponse insertBorrower(BorrowerResponse borrowerResponse);

    // PUT METHODS ===== //
    BorrowerResponse updateBorrower(BorrowerResponse borrowerResponse, Integer borrowerId);

    // PATCH METHODS ===== //
    BorrowerResponse patchBorrower(BorrowerResponse borrowerResponse, Integer borrowerId);

    // DELETE METHODS ===== //
    void deleteBorrower(Integer borrowerId);
}
