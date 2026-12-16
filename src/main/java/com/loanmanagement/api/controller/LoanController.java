package com.loanmanagement.api.controller;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.service.LoanService;
import com.loanmanagement.api.dto.LoanResponse;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// IMPORT SPRING LIBRARY ===== //
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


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

    @PostMapping
    public ResponseEntity<LoanResponse> insertLoan(@RequestBody LoanResponse loanResponse) {

        LoanResponse loanInserted = loanService.insertLoan(loanResponse);

        return ResponseEntity.status(HttpStatus.CREATED).body(loanInserted);
    }

    @PutMapping("/{loanId}")
    public ResponseEntity<LoanResponse> updateLoan(@RequestBody LoanResponse loanResponse, @PathVariable Integer loanId) {

        LoanResponse loanUpdated = loanService.updateLoan(loanResponse, loanId);

        return ResponseEntity.status(HttpStatus.OK).body(loanUpdated);
    }

    @PatchMapping("/{loanId}")
    public ResponseEntity<LoanResponse> patchLoan(@RequestBody LoanResponse loanResponse, @PathVariable Integer loanId) {

        LoanResponse loanPatched = loanService.patchLoan(loanResponse, loanId);

        return ResponseEntity.status(HttpStatus.OK).body(loanPatched);
    }

    @DeleteMapping("/{loanId}")
    public ResponseEntity<Void> deleteLoan(@PathVariable Integer loanId) {

        loanService.deleteLoan(loanId);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
