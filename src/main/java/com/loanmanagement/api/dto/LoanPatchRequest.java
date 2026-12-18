package com.loanmanagement.api.dto;


// IMPORT JAVA LIBRARY ===== //
import java.math.BigDecimal;


// IMPORT JAKARTA LIBRARY ===== //
import jakarta.validation.constraints.*;


// MAIN CLASS ===== //
public class LoanPatchRequest {

    // VARIABLES ===== //
    private Integer loanBorrowerId;

    @Positive(message = "Loan amount must be greater than 0.")
    @DecimalMax(value = "100000.00", message = "Loan amount has maximum limit of 100,000.00.")
    @Digits(integer = 12, fraction = 2, message = "Loan amount has a maximum of 12 digit integers and 2 digit decimals.")
    private BigDecimal loanPrincipalAmount;

    @Pattern(regexp = "SIMPLE|COMPOUND", message = "Loan interest type must either be \"SIMPLE\" or \"COMPOUND\".")
    @Size(max = 20, message = "Loan interest type cannot exceed 20 characters.")
    private String loanInterestType;

    @Positive(message = "Loan interest rate must be greater than 0.")
    @DecimalMin(value = "5.00", message = "Loan interest rate has minimum rate of 5%.")
    @Digits(integer = 5, fraction = 2, message = "Loan interest rate has a maximum of 5 digit integers and 2 digit decimals.")
    private BigDecimal loanInterestRate;

    @Positive(message = "Year of accumulation must be greater than 0.")
    @DecimalMax(value = "20.00", message = "Year of accumulation has a maximum limit of 20 years.")
    @Digits(integer = 5, fraction = 2, message = "Year of accumulation has a maximum of 5 digit integers and 2 digit decimals.")
    private BigDecimal loanNumberInYears;

    @Pattern(regexp = "ACTIVE|INACTIVE|FULLY PAID", message = "Loan status must be \"ACTIVE\", \"INACTIVE\", or \"FULLY PAID\".")
    private String loanStatus;

    public LoanPatchRequest() {}

    public LoanPatchRequest(
            Integer loanBorrowerId,
            BigDecimal loanPrincipalAmount,
            String loanInterestType,
            BigDecimal loanInterestRate,
            BigDecimal loanNumberInYears,
            String loanStatus
    ) {

        this.loanBorrowerId = loanBorrowerId;
        this.loanPrincipalAmount = loanPrincipalAmount;
        this.loanInterestType = loanInterestType;
        this.loanInterestRate = loanInterestRate;
        this.loanNumberInYears = loanNumberInYears;
        this.loanStatus = loanStatus;
    }

    public Integer getLoanBorrowerId() {

        return loanBorrowerId;
    }

    public void setLoanBorrowerId(Integer loanBorrowerId) {

        this.loanBorrowerId = loanBorrowerId;
    }

    public BigDecimal getLoanPrincipalAmount() {

        return loanPrincipalAmount;
    }

    public void setLoanPrincipalAmount(BigDecimal loanPrincipalAmount) {

        this.loanPrincipalAmount = loanPrincipalAmount;
    }

    public String getLoanInterestType() {

        return loanInterestType;
    }

    public void setLoanInterestType(String loanInterestType) {

        this.loanInterestType = loanInterestType;
    }

    public BigDecimal getLoanInterestRate() {

        return loanInterestRate;
    }

    public void setLoanInterestRate(BigDecimal loanInterestRate) {

        this.loanInterestRate = loanInterestRate;
    }

    public BigDecimal getLoanNumberInYears() {

        return loanNumberInYears;
    }

    public void setLoanNumberInYears(BigDecimal loanNumberInYears) {

        this.loanNumberInYears = loanNumberInYears;
    }

    public String getLoanStatus() {

        return loanStatus;
    }

    public void setLoanStatus(String loanStatus) {

        this.loanStatus = loanStatus;
    }
}
