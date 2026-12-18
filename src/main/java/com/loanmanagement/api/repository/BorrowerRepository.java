package com.loanmanagement.api.repository;


// IMPORT JAVA PACKAGES ===== //
import com.loanmanagement.api.dto.BorrowerPostRequest;
import com.loanmanagement.api.dto.BorrowerPutRequest;
import com.loanmanagement.api.dto.BorrowerPatchRequest;
import com.loanmanagement.api.dto.BorrowerResponse;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// MAIN CLASS ===== //
public interface BorrowerRepository {

    // GET METHODS ===== //
    List<BorrowerResponse> getAllBorrowers();
    BorrowerResponse getBorrowerById(Integer borrowerId);

    // POST METHODS ===== //
    Integer insertBorrower(BorrowerPostRequest borrowerRequest);

    // PUT METHODS ===== //
    Integer updateBorrower(BorrowerPutRequest borrowerRequest, Integer borrowerId);

    // PATCH METHODS ===== //
    Integer patchBorrower(BorrowerPatchRequest borrowerRequest, Integer borrowerId);

    // DELETE METHODS ===== //
    Integer deleteBorrower(Integer borrowerId);
}
