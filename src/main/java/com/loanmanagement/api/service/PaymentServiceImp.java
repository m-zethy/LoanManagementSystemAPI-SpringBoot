package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.*;


// IMPORT JAVA LIBRARY ===== //
import java.math.BigDecimal;
import java.util.List;


// IMPORT SPRING LIBRARY ===== //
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
    private final LoanRepository loanRepository;


    // CONSTRUCTOR ===== //
    public PaymentServiceImp(PaymentRepository paymentRepository, LoanRepository loanRepository) {

        this.paymentRepository = paymentRepository;
        this.loanRepository = loanRepository;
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

        Integer loanId = paymentRequest.getPaymentLoanId();
        LoanResponse loanResponse = loanRepository.getLoanById(loanId);

        if (loanResponse == null) {

            throw new ResponseStatusException(HttpStatus.CONFLICT, "Loan ID " + loanId + " not found for payment..");
        }

        String loanStatus = loanResponse.getLoanStatus();

        if (!loanStatus.equals("ACTIVE")) {

            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cannot accept payment for a " + loanStatus.toLowerCase() + " loan.");
        }

        BigDecimal outstandingBalance = loanResponse.getLoanOutstandingBalance();

        if (outstandingBalance.compareTo(paymentRequest.getPaymentAmount()) > 0) {

            throw new ResponseStatusException(HttpStatus.CONFLICT, "Payment amount cannot exceed the outstanding balance.");
        }

        Integer paymentInserted = paymentRepository.insertPayment(paymentRequest);

        if (outstandingBalance.compareTo(paymentRequest.getPaymentAmount()) == 0) {

            LoanPatchRequest loanPatched = new LoanPatchRequest();
            loanPatched.setLoanStatus("FULLY PAID");

            loanRepository.patchLoan(loanPatched, loanId);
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
