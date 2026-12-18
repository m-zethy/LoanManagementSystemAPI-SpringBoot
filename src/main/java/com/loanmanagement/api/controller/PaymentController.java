package com.loanmanagement.api.controller;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.PaymentPostRequest;
import com.loanmanagement.api.dto.PaymentPutRequest;
import com.loanmanagement.api.dto.PaymentPatchRequest;
import com.loanmanagement.api.dto.PaymentResponse;
import com.loanmanagement.api.service.PaymentService;


// IMPORT SPRING LIBRARY ===== //
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// IMPORT JAKARTA LIBRARY ===== //
import jakarta.validation.Valid;


// MAIN CLASS ===== //
@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    // VARIABLES ===== //
    private final PaymentService paymentService;


    // CONSTRUCTOR ===== //
    public PaymentController(PaymentService paymentService) {

        this.paymentService = paymentService;
    }


    // METHODS ===== //
    @GetMapping
    public List<PaymentResponse> getAllPayments() {

        return paymentService.getAllPayments();
    }

    @GetMapping("/{paymentId}")
    public PaymentResponse getPaymentByInt(@PathVariable Integer paymentId) {

        return paymentService.getPaymentById(paymentId);
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> insertPayment(@Valid @RequestBody PaymentPostRequest paymentRequest) {

        PaymentResponse paymentInserted = paymentService.insertPayment(paymentRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(paymentInserted);
    }

    @PutMapping("/{paymentId}")
    public ResponseEntity<PaymentResponse> updatePayment(@Valid @RequestBody PaymentPutRequest paymentRequest, @PathVariable Integer paymentId) {

        PaymentResponse paymentUpdated = paymentService.updatePayment(paymentRequest, paymentId);

        return ResponseEntity.status(HttpStatus.OK).body(paymentUpdated);
    }

    @PatchMapping("/{paymentId}")
    public ResponseEntity<PaymentResponse> patchPayment(@Valid @RequestBody PaymentPatchRequest paymentRequest, @PathVariable Integer paymentId) {

        PaymentResponse paymentPatched = paymentService.patchPayment(paymentRequest, paymentId);

        return ResponseEntity.status(HttpStatus.OK).body(paymentPatched);
    }

    @DeleteMapping("/{paymentId}")
    public ResponseEntity<Void> deletePayment(@PathVariable Integer paymentId) {

        paymentService.deletePayment(paymentId);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
