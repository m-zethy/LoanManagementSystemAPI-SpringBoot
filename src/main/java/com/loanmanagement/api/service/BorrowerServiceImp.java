package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.BorrowerPostRequest;
import com.loanmanagement.api.dto.BorrowerPutRequest;
import com.loanmanagement.api.dto.BorrowerPatchRequest;
import com.loanmanagement.api.dto.BorrowerResponse;
import com.loanmanagement.api.repository.BorrowerRepository;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// IMPORT SPRING LIBRARY ===== //
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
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

    @Override
    public BorrowerResponse getBorrowerById(Integer borrowerId) {

        try {

            return borrowerRepository.getBorrowerById(borrowerId);
        } catch (EmptyResultDataAccessException e) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Borrower not found.");
        }
    }

    @Override
    public BorrowerResponse insertBorrower(BorrowerPostRequest borrowerRequest) {

        Integer borrowerId = borrowerRepository.insertBorrower(borrowerRequest);

        return borrowerRepository.getBorrowerById(borrowerId);
    }

    @Override
    public BorrowerResponse updateBorrower(BorrowerPutRequest borrowerRequest, Integer borrowerId) {

        Integer rowsAffected = borrowerRepository.updateBorrower(borrowerRequest, borrowerId);

        if (rowsAffected == 0) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Borrower not found.");
        }

        return borrowerRepository.getBorrowerById(borrowerId);
    }

    @Override
    public BorrowerResponse patchBorrower(BorrowerPatchRequest borrowerRequest, Integer borrowerId) {

        Integer rowsAffected = borrowerRepository.patchBorrower(borrowerRequest, borrowerId);

        if (rowsAffected == 0) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Borrower not found.");
        }

        return borrowerRepository.getBorrowerById(borrowerId);
    }

    @Override
    public void deleteBorrower(Integer borrowerId) {

        Integer rowsAffected = borrowerRepository.deleteBorrower(borrowerId);

        if (rowsAffected == 0) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Borrower not found.");
        }
    }
}
