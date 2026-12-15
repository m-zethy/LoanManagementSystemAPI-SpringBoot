package com.loanmanagement.api.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.BorrowerResponse;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// IMPORT SPRING LIBRARY ===== //
import org.springframework.stereotype.Service;


// MAIN CLASS ===== //
@Service
public class BorrowerServiceImp implements BorrowerService {


    // METHODS ===== //
    @Override
    public List<BorrowerResponse> getBorrowerMessage() {
        return List.of(
                new BorrowerResponse(1, "John", "Doe", "john@example.com"),
                new BorrowerResponse(2, "Matt", "Zack", "matt@example.com"),
                new BorrowerResponse(3, "Shiela", "Mira", "shiela@example.com")
        );
    }
}
