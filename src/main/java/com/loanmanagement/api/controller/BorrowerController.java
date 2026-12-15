package com.loanmanagement.api.controller;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.BorrowerResponse;
import com.loanmanagement.api.service.BorrowerService;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// IMPORT SRPING LIBRARY ===== //
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


// MAIN CLASS ===== //
@RestController
public class BorrowerController {

    // VARIABLES ===== //
    private final BorrowerService borrowerService;

    public BorrowerController(BorrowerService borrowerService) {

        this.borrowerService = borrowerService;
    }

    // METHODS ===== //
    @GetMapping("/api/borrowers")
    public List<BorrowerResponse> getAllBorrowers() {

        return borrowerService.getAllBorrowers();
    }

    @GetMapping("/{borrowerId}")
    public BorrowerResponse getBorrowerById(@PathVariable Integer borrowerId) {

        return borrowerService.getBorrowerById(borrowerId);
    }
}
