package com.loanmanagement.api.repository;


// IMPORT JAVA PACKAGES ===== //
import com.loanmanagement.api.dto.BorrowerResponse;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// MAIN CLASS ===== //
public interface BorrowerRepository {

    List<BorrowerResponse> getAllBorrowers();

    BorrowerResponse getBorrowerById(Integer borrowerId);
}
