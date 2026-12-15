package com.loanmanagement.api.dto;


// IMPORT JAVA LIBRARY ===== //
import java.time.LocalDate;
import java.time.LocalDateTime;


// MAIN CLASS ===== //
public class BorrowerResponse {

    private Integer borrowerId;
    private String borrowerName;
    private LocalDate borrowerBirthday;
    private Character borrowerGender;
    private String borrowerAddress;
    private String borrowerPhoneNo;
    private String borrowerEmailAddress;
    private String borrowerStatus;
    private LocalDateTime borrowerDateOfCreation;
    private LocalDateTime borrowerLatestUpdate;

    public BorrowerResponse(
            Integer borrowerId,
            String borrowerName,
            LocalDate borrowerBirthday,
            Character borrowerGender,
            String borrowerAddress,
            String borrowerPhoneNo,
            String borrowerEmailAddress,
            String borrowerStatus,
            LocalDateTime borrowerDateOfCreation,
            LocalDateTime borrowerLatestUpdate
    ) {

        this.borrowerId = borrowerId;
        this.borrowerName = borrowerName;
        this.borrowerBirthday = borrowerBirthday;
        this.borrowerGender = borrowerGender;
        this.borrowerAddress = borrowerAddress;
        this.borrowerPhoneNo = borrowerPhoneNo;
        this.borrowerEmailAddress = borrowerEmailAddress;
        this.borrowerStatus = borrowerStatus;
        this.borrowerDateOfCreation = borrowerDateOfCreation;
        this.borrowerLatestUpdate = borrowerLatestUpdate;
    }

    public Integer getBorrowerId() {

        return borrowerId;
    }

    public String getBorrowerName() {

        return borrowerName;
    }

    public LocalDate getBorrowerBirthday() {

        return borrowerBirthday;
    }

    public Character getBorrowerGender() {

        return borrowerGender;
    }

    public String getBorrowerAddress() {

        return borrowerAddress;
    }

    public String getBorrowerPhoneNo() {

        return borrowerPhoneNo;
    }

    public String getBorrowerEmailAddress() {

        return borrowerEmailAddress;
    }

    public String getBorrowerStatus() {

        return borrowerStatus;
    }

    public LocalDateTime getBorrowerDateOfCreation() {

        return borrowerDateOfCreation;
    }

    public LocalDateTime getBorrowerLatestUpdate() {

        return borrowerLatestUpdate;
    }
}
