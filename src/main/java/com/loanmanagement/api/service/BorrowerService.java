package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.BorrowerResponse;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// MAIN INTERFACE ===== //
public interface BorrowerService {

    // METHODS ===== //
    List<BorrowerResponse> getAllBorrowers();

    BorrowerResponse getBorrowerById(Integer borrowerId);
}
