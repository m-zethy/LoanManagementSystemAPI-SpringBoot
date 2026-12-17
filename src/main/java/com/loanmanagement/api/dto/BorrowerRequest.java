package com.loanmanagement.api.dto;


// IMPORT JAVA LIBRARY ===== //
import java.time.LocalDate;


// IMPORT JAKARTA LIBRARY ===== //
import jakarta.validation.constraints.*;


// MAIN CLASS ===== //
public class BorrowerRequest {

    // VARIABLES ===== //
    @NotBlank(message = "Borrower name is required.")
    @Size(max = 100, message = "Borrower name cannot exceed 100 characters.")
    private String borrowerName;

    @NotNull(message = "Borrower date of birth is required.")
    @Past(message = "Borrower date of birth must be from the past dates.")
    private LocalDate borrowerBirthday;

    private Character borrowerGender;

    @Size(max = 255, message = "Borrower address cannot exceed 255 characters.")
    private String borrowerAddress;

    @NotBlank(message = "Borrower phone number is required.")
    @Size(max = 20, message = "Borrower phone number cannot exceed 20 characters.")
    private String borrowerPhoneNo;

    @Email(message = "Borrower email address must follow a proper email format.")
    @Size(max = 50, message = "Borrower email address cannot exceed 50 characters.")
    private String borrowerEmailAddress;

    @Pattern(regexp = "ACTIVE|INACTIVE", message = "Borrower status must either be \"ACTIVE\" or \"INACTIVE\".")
    private String borrowerStatus;


    // CONSTRUCTORS ===== //
    public BorrowerRequest() {}

    public BorrowerRequest(
            String borrowerName,
            LocalDate borrowerBirthday,
            Character borrowerGender,
            String borrowerAddress,
            String borrowerPhoneNo,
            String borrowerEmailAddress,
            String borrowerStatus
    ) {

        this.borrowerName = borrowerName;
        this.borrowerBirthday = borrowerBirthday;
        this.borrowerGender = borrowerGender;
        this.borrowerAddress = borrowerAddress;
        this.borrowerPhoneNo = borrowerPhoneNo;
        this.borrowerEmailAddress = borrowerEmailAddress;
        this.borrowerStatus = borrowerStatus;
    }


    // GET METHODS ===== //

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


    // SET METHODS ===== //

    public void setBorrowerName(String borrowerName) {

        this.borrowerName = borrowerName;
    }

    public void setBorrowerBirthday(LocalDate borrowerBirthday) {

        this.borrowerBirthday = borrowerBirthday;
    }

    public void setBorrowerGender(Character borrowerGender) {

        this.borrowerGender = borrowerGender;
    }

    public void setBorrowerAddress(String borrowerAddress) {

        this.borrowerAddress = borrowerAddress;
    }

    public void setBorrowerPhoneNo(String borrowerPhoneNo) {

        this.borrowerPhoneNo = borrowerPhoneNo;
    }

    public void setBorrowerEmailAddress(String borrowerEmailAddress) {

        this.borrowerEmailAddress = borrowerEmailAddress;
    }

    public void setBorrowerStatus(String borrowerStatus) {

        this.borrowerStatus = borrowerStatus;
    }


    // HELPER METHODS ===== //
    @AssertTrue(message = "Borrower gender must either be \"M\" or \"F\".")
    private boolean isGenderValid() {

        return borrowerGender == null || borrowerGender == 'M' || borrowerGender == 'F';
    }
}
