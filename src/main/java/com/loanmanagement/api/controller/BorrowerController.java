package com.loanmanagement.api.controller;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.BorrowerResponse;
import com.loanmanagement.api.service.BorrowerService;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// IMPORT SPRING LIBRARY ===== //
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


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

    @PostMapping
    public ResponseEntity<BorrowerResponse> insertBorrower(@RequestBody BorrowerResponse borrowerResponse) {

        BorrowerResponse borrowerInserted = borrowerService.insertBorrower(borrowerResponse);

        return ResponseEntity.status(HttpStatus.CREATED).body(borrowerInserted);
    }

    @PutMapping("/{borrowerId}")
    public ResponseEntity<BorrowerResponse> updateBorrower(@RequestBody BorrowerResponse borrowerResponse, @PathVariable Integer borrowerId) {

        BorrowerResponse borrowerUpdated = borrowerService.updateBorrower(borrowerResponse, borrowerId);

        return ResponseEntity.status(HttpStatus.OK).body(borrowerUpdated);
    }

    @PatchMapping("/{borrowerId}")
    public ResponseEntity<BorrowerResponse> patchBorrower(@RequestBody BorrowerResponse borrowerResponse, @PathVariable Integer borrowerId) {

        BorrowerResponse borrowerPatched = borrowerService.patchBorrower(borrowerResponse, borrowerId);

        return ResponseEntity.status(HttpStatus.OK).body(borrowerPatched);
    }

    @DeleteMapping("/{borrowerId}")
    public ResponseEntity<Void> deleteBorrower(@PathVariable Integer borrowerId) {

        borrowerService.deleteBorrower(borrowerId);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
