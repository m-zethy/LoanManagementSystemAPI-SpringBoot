package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.*;
import com.loanmanagement.api.repository.LoanRepository;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// IMPORT SPRING LIBRARY ===== //
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


// MAIN CLASS ===== //
@Service
public class LoanServiceImp implements LoanService {

    // VARIABLES ===== //
    private final LoanRepository loanRepository;


    // CONSTRUCTOR ===== //
    public LoanServiceImp(LoanRepository loanRepository) {

        this.loanRepository = loanRepository;
    }


    // METHODS ===== //
    @Override
    public List<LoanResponse> getAllLoans() {

        return loanRepository.getAllLoans();
    }

    @Override
    public LoanResponse getLoanById(Integer loanId) {

        try {

            return loanRepository.getLoanById(loanId);
        } catch (EmptyResultDataAccessException e) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found.");
        }
    }

    @Override
    public List<PaymentResponse> getAllPaymentsByLoan(Integer loanId) {

        return loanRepository.getAllPaymentsByLoan(loanId);
    }

    @Override
    public PaymentResponse getPaymentByLoan(Integer loanID, Integer paymentId) {

        try {

            return loanRepository.getPaymentByLoan(loanID, paymentId);
        } catch (EmptyResultDataAccessException e) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found.");
        }
    }

    @Override
    public LoanResponse insertLoan(LoanPostRequest loanRequest) {

        Integer loanInserted = loanRepository.insertLoan(loanRequest);

        return loanRepository.getLoanById(loanInserted);
    }

    @Override
    public LoanResponse updateLoan(LoanPutRequest loanRequest, Integer loanId) {

        Integer loanUpdated = loanRepository.updateLoan(loanRequest, loanId);

        if (loanUpdated == 0) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found.");
        }

        return loanRepository.getLoanById(loanId);
    }

    @Override
    public LoanResponse patchLoan(LoanPatchRequest loanRequest, Integer loanId) {

        Integer loanPatched = loanRepository.patchLoan(loanRequest, loanId);

        if (loanPatched == 0) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found.");
        }

        return loanRepository.getLoanById(loanId);
    }

    @Override
    public void deleteLoan(Integer loanId) {

        Integer loanDeleted = loanRepository.deleteLoan(loanId);

        if (loanDeleted == 0) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found.");
        }
    }
}
