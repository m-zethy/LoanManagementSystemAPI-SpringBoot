package com.loanmanagement.api.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentPatchRequest {

    @Size(max = 100, message = "Payment title cannot exceed 100 characters.")
    private String paymentTitle;

    private Integer paymentLoanId;

    @Positive(message = "Payment amount must be greater than 0.")
    @DecimalMin(value = "1000.00", message = "Payment amount has a minimum limit of 1000.00.")
    @Digits(integer = 12, fraction = 2, message = "Loan amount has a maximum of 12 digit integers and 2 digit decimals.")
    private BigDecimal paymentAmount;

    @Pattern(regexp = "CASH|BANK TRANSFER|CHECK", message = "Loan status must be \"CASH\", \"BANK TRANSFER\", or \"CHECK\".")
    private String paymentMethod;

    public PaymentPatchRequest() {}

    public PaymentPatchRequest(
            String paymentTitle,
            Integer paymentLoanId,
            BigDecimal paymentAmount,
            String paymentMethod
    ) {

        this.paymentTitle = paymentTitle;
        this.paymentLoanId = paymentLoanId;
        this.paymentAmount = paymentAmount;
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentTitle() {

        return paymentTitle;
    }

    public void setPaymentTitle(String paymentTitle) {

        this.paymentTitle = paymentTitle;
    }

    public Integer getPaymentLoanId() {

        return paymentLoanId;
    }

    public void setPaymentLoanId(Integer paymentLoanId) {

        this.paymentLoanId = paymentLoanId;
    }

    public BigDecimal getPaymentAmount() {

        return paymentAmount;
    }

    public void setPaymentAmount(BigDecimal paymentAmount) {

        this.paymentAmount = paymentAmount;
    }

    public String getPaymentMethod() {

        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {

        this.paymentMethod = paymentMethod;
    }
}
