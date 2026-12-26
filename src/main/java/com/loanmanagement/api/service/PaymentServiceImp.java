package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.*;


// IMPORT JAVA LIBRARY ===== //
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


// IMPORT SPRING LIBRARY ===== //
import com.loanmanagement.api.repository.BorrowerRepository;
import com.loanmanagement.api.repository.LoanRepository;
import com.loanmanagement.api.repository.PaymentRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;


// MAIN CLASS ===== //
@Service
public class PaymentServiceImp implements PaymentService {

    // VARIABLES ===== //
    private final PaymentRepository paymentRepository;
    private final BorrowerRepository borrowerRepository;
    private final LoanService loanService;


    // CONSTRUCTOR ===== //
    public PaymentServiceImp(PaymentRepository paymentRepository, BorrowerRepository borrowerRepository, LoanService loanService) {

        this.paymentRepository = paymentRepository;
        this.borrowerRepository = borrowerRepository;
        this.loanService = loanService;
    }


    // METHODS ===== //
    @Override
    public List<PaymentResponse> getAllPayments() {

        return paymentRepository.getAllPayments();
    }

    @Override
    public PaymentResponse getPaymentById(Integer paymentId) {

        try {

            return paymentRepository.getPaymentById(paymentId);
        } catch (EmptyResultDataAccessException e) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found.");
        }
    }

    @Transactional
    @Override
    public PaymentResponse insertPayment(PaymentPostRequest paymentRequest) {

        System.out.println("STARTING PAYMENT");

        Integer loanId = paymentRequest.getPaymentLoanId();
        LoanResponse loanResponse = loanService.getLoanById(loanId);

        if (loanResponse == null) {

            throw new ResponseStatusException(HttpStatus.CONFLICT, "Loan ID " + loanId + " not found for payment.");
        }
        System.out.println("SECTION A");
        String loanStatus = loanResponse.getLoanStatus();

        if (!loanStatus.equals("ACTIVE")) {

            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cannot accept payment for a " + loanStatus.toLowerCase() + " loan.");
        }
        System.out.println("SECTION B");
        BigDecimal outstandingBalance = loanResponse.getLoanOutstandingBalance() == null ? BigDecimal.ZERO : loanResponse.getLoanOutstandingBalance();
        System.out.println("OUtstandingBalance = " + outstandingBalance);
        if (outstandingBalance.compareTo(paymentRequest.getPaymentAmount()) < 0) {
            System.out.println("EXCEEDED");
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Payment amount cannot exceed the outstanding balance.");
        }
        System.out.println("SECTION C");
        Integer paymentInserted = paymentRepository.insertPayment(paymentRequest);

        if (outstandingBalance.compareTo(paymentRequest.getPaymentAmount()) == 0) {

            LoanPatchRequest loanPatched = new LoanPatchRequest();
            loanPatched.setLoanStatus("FULLY PAID");

            loanService.patchLoan(loanPatched, loanId);
        }
        System.out.println("SECTION D");
        BorrowerResponse borrower = borrowerRepository.getBorrowerById(loanResponse.getLoanBorrowerId());
        List<LoanResponse> allLoansByBorrower = borrowerRepository.getAllLoansByBorrower(loanResponse.getLoanBorrowerId());

        if (borrower.getBorrowerStatus().equals("ACTIVE")) {

            boolean changeStatus = true;

            for (LoanResponse loan : allLoansByBorrower) {

                if (!loan.getLoanStatus().equals("FULLY PAID")) {

                    changeStatus = false;
                    break;
                }
            }

            if (changeStatus) {

                BorrowerPatchRequest borrowerRequest = new BorrowerPatchRequest();
                borrowerRequest.setBorrowerStatus("INACTIVE");

                borrowerRepository.patchBorrower(borrowerRequest, borrower.getBorrowerId());
            }
        } else if (borrower.getBorrowerStatus().equals("INACTIVE")) {

            for (LoanResponse loan : allLoansByBorrower) {

                if (!loan.getLoanStatus().equals("FULLY PAID")) {

                    BorrowerPatchRequest borrowerRequest = new BorrowerPatchRequest();
                    borrowerRequest.setBorrowerStatus("ACTIVE");

                    borrowerRepository.patchBorrower(borrowerRequest, borrower.getBorrowerId());
                    break;
                }
            }
        }

        return paymentRepository.getPaymentById(paymentInserted);
    }

    @Override
    public PaymentResponse updatePayment(PaymentPutRequest paymentRequest, Integer paymentId) {

        Integer rowsAffected = paymentRepository.updatePayment(paymentRequest, paymentId);

        if (rowsAffected == 0) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found.");
        }

        return paymentRepository.getPaymentById(paymentId);
    }

    @Override
    public PaymentResponse patchPayment(PaymentPatchRequest paymentRequest, Integer paymentId) {

        Integer rowsAffected = paymentRepository.patchPayment(paymentRequest, paymentId);

        if (rowsAffected == 0) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found.");
        }

        return paymentRepository.getPaymentById(paymentId);
    }

    @Transactional
    @Override
    public void deletePayment(Integer paymentId) {



        Integer rowsAffected = paymentRepository.deletePayment(paymentId);

        if (rowsAffected == 0) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found.");
        }
    }
}
