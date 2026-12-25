package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.*;
import com.loanmanagement.api.repository.BorrowerRepository;
import com.loanmanagement.api.repository.LoanRepository;
import com.loanmanagement.api.repository.PaymentRepository;
import com.loanmanagement.api.management.LoanCalculator;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// IMPORT SPRING LIBRARY ===== //
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;


// MAIN CLASS ===== //
@Service
public class LoanServiceImp implements LoanService {

    // VARIABLES ===== //
    private final BorrowerRepository borrowerRepository;
    private final LoanRepository loanRepository;
    private final PaymentRepository paymentRepository;

    private final LoanCalculator calculator = new LoanCalculator();


    // CONSTRUCTOR ===== //
    public LoanServiceImp(BorrowerRepository borrowerRepository, LoanRepository loanRepository, PaymentRepository paymentRepository) {

        this.borrowerRepository = borrowerRepository;
        this.loanRepository = loanRepository;
        this.paymentRepository = paymentRepository;
    }


    // METHODS ===== //
    @Override
    public List<LoanResponse> getAllLoans() {

        List<LoanResponse> allLoans = loanRepository.getAllLoans();

        if (!allLoans.isEmpty()) {

            for (LoanResponse loan : allLoans) {

                setDynamicAttributes(loan);
            }
        }

        return allLoans;
    }

    @Override
    public LoanResponse getLoanById(Integer loanId) {

        try {

            LoanResponse loan = loanRepository.getLoanById(loanId);

            setDynamicAttributes(loan);

            return loan;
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

    @Transactional
    @Override
    public LoanResponse insertLoan(LoanPostRequest loanRequest) {

        Integer loanInserted = loanRepository.insertLoan(loanRequest);

        BorrowerPatchRequest borrowerRequest = new BorrowerPatchRequest();
        borrowerRequest.setBorrowerStatus("ACTIVE");

        borrowerRepository.patchBorrower(borrowerRequest, loanRequest.getLoanBorrowerId());

        LoanResponse loan = loanRepository.getLoanById(loanInserted);

        setDynamicAttributes(loan);

        return loan;
    }

    @Override
    public LoanResponse updateLoan(LoanPutRequest loanRequest, Integer loanId) {

        Integer loanUpdated = loanRepository.updateLoan(loanRequest, loanId);

        if (loanUpdated == 0) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found.");
        }

        LoanResponse loan = loanRepository.getLoanById(loanId);

        setDynamicAttributes(loan);

        return  loan;
    }

    @Override
    public LoanResponse patchLoan(LoanPatchRequest loanRequest, Integer loanId) {

        Integer loanPatched = loanRepository.patchLoan(loanRequest, loanId);

        if (loanPatched == 0) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found.");
        }

        LoanResponse loan = loanRepository.getLoanById(loanId);

        setDynamicAttributes(loan);

        return loan;
    }

    @Override
    public void deleteLoan(Integer loanId) {

        Integer loanDeleted = loanRepository.deleteLoan(loanId);

        if (loanDeleted == 0) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found.");
        }
    }


    // HELPER METHODS ===== //
    private void setDynamicAttributes(LoanResponse loan) {

        loan.setLoanAccumulatedInterest(
                calculator.calculateAccumulatedInterest(
                        loan.getLoanPrincipalAmount(),
                        loan.getLoanInterestType(),
                        loan.getLoanInterestRate(),
                        loan.getLoanNumberInYears()
                )
        );

        loan.setLoanFutureValue(
                calculator.calculateFutureValue(
                        loan.getLoanPrincipalAmount(),
                        loan.getLoanInterestType(),
                        loan.getLoanInterestRate(),
                        loan.getLoanNumberInYears()
                )
        );

        loan.setLoanOutstandingBalance(
                calculator.calculateOutstandingBalance(
                        loan.getLoanPrincipalAmount(),
                        loan.getLoanInterestType(),
                        loan.getLoanInterestRate(),
                        loan.getLoanNumberInYears(),
                        paymentRepository.getPaymentSumByLoan(loan.getLoanId())
                )
        );
    }
}
