package com.loanmanagement.api.dto;

public class BorrowerResponse {

    private Integer borrowerId;
    private String firstName;
    private String lastName;
    private String email;

    public BorrowerResponse(Integer borrowerId, String firstName, String lastName, String email) {

        this.borrowerId = borrowerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public Integer getBorrowerId() {

        return borrowerId;
    }

    public String getFirstName() {

        return firstName;
    }

    public String getLastName() {

        return lastName;
    }

    public String getEmail() {

        return email;
    }
}
