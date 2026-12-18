package com.loanmanagement.api.dto;


// IMPORT JAVA LIBRARY ===== //
import java.math.BigDecimal;


// IMPORT JAKARTA LIBRARY ===== //
import jakarta.validation.constraints.*;


// MAIN CLASS ===== //
public class LoanPostRequest {

    // VARIABLES ===== //
    @NotNull(message = "Borrower ID is required for a loan.")
    private Integer loanBorrowerId;

    @NotNull(message = "Loan amount is required.")
    @Positive(message = "Loan amount must be greater than 0.")
    @DecimalMax(value = "100000.00", message = "Loan amount has maximum limit of 100,000.00.")
    @Digits(integer = 12, fraction = 2, message = "Loan amount has a maximum of 12 digit integers and 2 digit decimals.")
    private BigDecimal loanPrincipalAmount;

    @NotBlank(message = "Loan interest type is required.")
    @Pattern(regexp = "SIMPLE|COMPOUND", message = "Loan interest type must either be \"SIMPLE\" or \"COMPOUND\".")
    @Size(max = 20, message = "Loan interest type cannot exceed 20 characters.")
    private String loanInterestType;

    @NotNull(message = "Loan interest rate is required.")
    @Positive(message = "Loan interest rate must be greater than 0.")
    @DecimalMin(value = "5.00", message = "Loan interest rate has minimum rate of 5%.")
    @Digits(integer = 5, fraction = 2, message = "Loan interest rate has a maximum of 5 digit integers and 2 digit decimals.")
    private BigDecimal loanInterestRate;

    @NotNull(message = "Year of accumulation is required.")
    @Positive(message = "Year of accumulation must be greater than 0.")
    @DecimalMax(value = "20.00", message = "Year of accumulation has a maximum limit of 20 years.")
    @Digits(integer = 5, fraction = 2, message = "Year of accumulation has a maximum of 5 digit integers and 2 digit decimals.")
    private BigDecimal loanNumberInYears;

    public LoanPostRequest() {}

    public LoanPostRequest(
            Integer loanBorrowerId,
            BigDecimal loanPrincipalAmount,
            String loanInterestType,
            BigDecimal loanInterestRate,
            BigDecimal loanNumberInYears
    ) {

        this.loanBorrowerId = loanBorrowerId;
        this.loanPrincipalAmount = loanPrincipalAmount;
        this.loanInterestType = loanInterestType;
        this.loanInterestRate = loanInterestRate;
        this.loanNumberInYears = loanNumberInYears;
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
}
