package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.*;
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
    public List<LoanResponse> getAllLoansByBorrower(Integer borrowerId) {

        return borrowerRepository.getAllLoansByBorrower(borrowerId);
    }

    @Override
    public LoanResponse getLoanByBorrower(Integer borrowerId, Integer loanId) {

        try {

            return borrowerRepository.getLoanByBorrower(borrowerId, loanId);
        } catch (EmptyResultDataAccessException e) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found.");
        }
    }

    @Override
    public List<PaymentResponse> getAllPaymentsByBorrower(Integer borrowerId) {

        return borrowerRepository.getAllPaymentsByBorrower(borrowerId);
    }

    @Override
    public PaymentResponse getPaymentByBorrower(Integer borrowerId, Integer paymentId) {

        try {

            return borrowerRepository.getPaymentByBorrower(borrowerId, paymentId);
        } catch (EmptyResultDataAccessException e) {

            throw new ResponseStatusException(HttpStatus.NO_CONTENT, "Payment not found.");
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
