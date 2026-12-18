package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.PaymentPostRequest;
import com.loanmanagement.api.dto.PaymentPutRequest;
import com.loanmanagement.api.dto.PaymentPatchRequest;
import com.loanmanagement.api.dto.PaymentResponse;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// IMPORT SPRING LIBRARY ===== //
import com.loanmanagement.api.repository.PaymentRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


// MAIN CLASS ===== //
@Service
public class PaymentServiceImp implements PaymentService {

    // VARIABLES ===== //
    private final PaymentRepository paymentRepository;

    // CONSTRUCTOR ===== //
    public PaymentServiceImp(PaymentRepository paymentRepository) {

        this.paymentRepository = paymentRepository;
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

    @Override
    public PaymentResponse insertPayment(PaymentPostRequest paymentRequest) {

        Integer paymentInserted = paymentRepository.insertPayment(paymentRequest);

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

    @Override
    public void deletePayment(Integer paymentId) {

        Integer rowsAffected = paymentRepository.deletePayment(paymentId);

        if (rowsAffected == 0) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found.");
        }
    }
}
