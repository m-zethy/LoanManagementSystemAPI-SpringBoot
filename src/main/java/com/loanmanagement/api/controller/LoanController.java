package com.loanmanagement.api.controller;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.*;
import com.loanmanagement.api.service.LoanService;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// IMPORT SPRING LIBRARY ===== //
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


// IMPORT JAKARTA LIBRARY ===== //
import jakarta.validation.Valid;


// MAIN CLASS ===== //
@RestController
@RequestMapping("/api/loans")
public class LoanController {

    // VARIABLES ===== //
    private final LoanService loanService;


    // CONSTRUCTOR ===== //
    public LoanController(LoanService loanService) {

        this.loanService = loanService;
    }


    // METHODS ===== //
    @GetMapping
    public List<LoanResponse> getAllLoans() {

        return loanService.getAllLoans();
    }

    @GetMapping("/{loanId}")
    public LoanResponse getLoanById(@PathVariable Integer loanId) {

        return loanService.getLoanById(loanId);
    }

    @GetMapping("/{loanId}/payments")
    public List<PaymentResponse> getAllPaymentsByLoan(@PathVariable Integer loanId) {

        return loanService.getAllPaymentsByLoan(loanId);
    }

    @GetMapping("/{loanId}/payments/{paymentId}")
    public PaymentResponse getPaymentByBorrower(@PathVariable Integer loanId, @PathVariable Integer paymentId) {

        return loanService.getPaymentByLoan(loanId, paymentId);
    }

    @PostMapping
    public ResponseEntity<LoanResponse> insertLoan(@Valid @RequestBody LoanPostRequest loanRequest) {

        LoanResponse loanInserted = loanService.insertLoan(loanRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(loanInserted);
    }

    @PutMapping("/{loanId}")
    public ResponseEntity<LoanResponse> updateLoan(@Valid @RequestBody LoanPutRequest loanRequest, @PathVariable Integer loanId) {

        LoanResponse loanUpdated = loanService.updateLoan(loanRequest, loanId);

        return ResponseEntity.status(HttpStatus.OK).body(loanUpdated);
    }

    @PatchMapping("/{loanId}")
    public ResponseEntity<LoanResponse> patchLoan(@Valid @RequestBody LoanPatchRequest loanRequest, @PathVariable Integer loanId) {

        LoanResponse loanPatched = loanService.patchLoan(loanRequest, loanId);

        return ResponseEntity.status(HttpStatus.OK).body(loanPatched);
    }

    @DeleteMapping("/{loanId}")
    public ResponseEntity<Void> deleteLoan(@PathVariable Integer loanId) {

        loanService.deleteLoan(loanId);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
