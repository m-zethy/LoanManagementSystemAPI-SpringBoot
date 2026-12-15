package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.BorrowerResponse;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// IMPORT SPRING LIBRARY ===== //
import com.loanmanagement.api.repository.BorrowerRepository;
import org.springframework.stereotype.Service;


// MAIN CLASS ===== //
@Service
public class BorrowerServiceImp implements BorrowerService {

    // VARIABLES ===== //
    private final BorrowerRepository borrowerRepository;


    // CONSTRUCTOR ===== //
    public BorrowerServiceImp(BorrowerRepository borrowerRepository) {

        this.borrowerRepository = borrowerRepository;
    }


    // METHODS ===== //
    @Override
    public List<BorrowerResponse> getAllBorrowers() {

        return borrowerRepository.getAllBorrowers();
    }
}
