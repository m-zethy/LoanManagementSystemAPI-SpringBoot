package com.loanmanagement.api.controller;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.BorrowerPostRequest;
import com.loanmanagement.api.dto.BorrowerPutRequest;
import com.loanmanagement.api.dto.BorrowerPatchRequest;
import com.loanmanagement.api.dto.BorrowerResponse;
import com.loanmanagement.api.dto.LoanResponse;
import com.loanmanagement.api.dto.PaymentResponse;
import com.loanmanagement.api.service.BorrowerService;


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
@RequestMapping("/api/borrowers")
public class BorrowerController {

    // VARIABLES ===== //
    private final BorrowerService borrowerService;

    public BorrowerController(BorrowerService borrowerService) {

        this.borrowerService = borrowerService;
    }

    // METHODS ===== //
    @GetMapping
    public List<BorrowerResponse> getAllBorrowers() {

        return borrowerService.getAllBorrowers();
    }

    @GetMapping("/{borrowerId}")
    public BorrowerResponse getBorrowerById(@PathVariable Integer borrowerId) {

        return borrowerService.getBorrowerById(borrowerId);
    }

    @GetMapping("/{borrowerId}/loans")
    public List<LoanResponse> getAllLoansByBorrower(@PathVariable  Integer borrowerId) {

        return borrowerService.getAllLoansByBorrower(borrowerId);
    }

    @GetMapping("/{borrowerId}/loans/{loanId}")
    public LoanResponse getLoanByBorrower(@PathVariable Integer borrowerId, @PathVariable Integer loanId) {

        return borrowerService.getLoanByBorrower(borrowerId, loanId);
    }

    @GetMapping("/{borrowerId}/payments")
    public List<PaymentResponse> getAllPaymentsByBorrower(Integer borrowerId) {

        return borrowerService.getAllPaymentsByBorrower(borrowerId);
    }

    @GetMapping("/{borrowerId}/payments/{paymentId}")
    public PaymentResponse getPaymentByBorrower(Integer borrowerId, Integer paymentId) {

        return borrowerService.getPaymentByBorrower(borrowerId, paymentId);
    }

    @PostMapping
    public ResponseEntity<BorrowerResponse> insertBorrower(@Valid @RequestBody BorrowerPostRequest borrowerRequest) {

        BorrowerResponse borrowerInserted = borrowerService.insertBorrower(borrowerRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(borrowerInserted);
    }

    @PutMapping("/{borrowerId}")
    public ResponseEntity<BorrowerResponse> updateBorrower(@Valid @RequestBody BorrowerPutRequest borrowerRequest, @PathVariable Integer borrowerId) {

        BorrowerResponse borrowerUpdated = borrowerService.updateBorrower(borrowerRequest, borrowerId);

        return ResponseEntity.status(HttpStatus.OK).body(borrowerUpdated);
    }

    @PatchMapping("/{borrowerId}")
    public ResponseEntity<BorrowerResponse> patchBorrower(@Valid @RequestBody BorrowerPatchRequest borrowerRequest, @PathVariable Integer borrowerId) {

        BorrowerResponse borrowerPatched = borrowerService.patchBorrower(borrowerRequest, borrowerId);

        return ResponseEntity.status(HttpStatus.OK).body(borrowerPatched);
    }

    @DeleteMapping("/{borrowerId}")
    public ResponseEntity<Void> deleteBorrower(@PathVariable Integer borrowerId) {

        borrowerService.deleteBorrower(borrowerId);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
