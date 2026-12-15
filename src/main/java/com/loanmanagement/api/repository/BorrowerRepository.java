package com.loanmanagement.api.repository;


// IMPORT JAVA PACKAGES ===== //
import com.loanmanagement.api.dto.BorrowerResponse;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// MAIN CLASS ===== //
public interface BorrowerRepository {

    // GET METHODS ===== //
    List<BorrowerResponse> getAllBorrowers();
    BorrowerResponse getBorrowerById(Integer borrowerId);

    // POST METHODS ===== //
    Integer insertBorrower(BorrowerResponse borrowerResponse);

    // PUT METHODS ===== //
    Integer updateBorrower(BorrowerResponse borrowerResponse, Integer borrowerId);

    // PATCH METHODS ===== //
    Integer patchBorrower(BorrowerResponse borrowerResponse, Integer borrowerId);

    // DELETE METHODS ===== //
    Integer deleteBorrower(Integer borrowerId);
}
