package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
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
    public BorrowerResponse insertBorrower(BorrowerResponse borrowerResponse) {

        Integer borrowerId = borrowerRepository.insertBorrower(borrowerResponse);

        return borrowerRepository.getBorrowerById(borrowerId);
    }

    @Override
    public BorrowerResponse updateBorrower(BorrowerResponse borrowerResponse, Integer borrowerId) {

        Integer rowsAffected = borrowerRepository.updateBorrower(borrowerResponse, borrowerId);

        if (rowsAffected == 0) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Borrower not found.");
        }

        return borrowerRepository.getBorrowerById(borrowerId);
    }

    @Override
    public BorrowerResponse patchBorrower(BorrowerResponse borrowerResponse, Integer borrowerId) {

        Integer rowsAffected = borrowerRepository.patchBorrower(borrowerResponse, borrowerId);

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
