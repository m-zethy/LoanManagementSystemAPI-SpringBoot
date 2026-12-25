package com.loanmanagement.api.management;


// IMPORT JAVA LIBRARY ===== //
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;


// MAIN CLASS ===== //
public class LoanCalculator {

    public BigDecimal calculateAccumulatedInterest(
            BigDecimal principalAmount,
            String interestType,
            BigDecimal annualInterestRate,
            BigDecimal numberOfYears
    ) {

        BigDecimal annualInterestRate_Decimal = annualInterestRate.divide(new BigDecimal("100"));

        switch (interestType) {

            case "SIMPLE":
                return calculateSimpleInterest(principalAmount, annualInterestRate_Decimal, numberOfYears);

            case "COMPOUND":
                return calculateCompoundInterest(principalAmount, annualInterestRate_Decimal, numberOfYears);

            default:
                return null;
        }
    }

    public BigDecimal calculateFutureValue(
            BigDecimal principalAmount,
            String interestType,
            BigDecimal annualInterestRate,
            BigDecimal numberOfYears
    ) {

        BigDecimal annualInterestRate_Decimal = annualInterestRate.divide(new BigDecimal("100"));

        switch (interestType) {

            case "SIMPLE":
                return calculateSimpleInterestFV(principalAmount, annualInterestRate_Decimal, numberOfYears);

            case "COMPOUND":
                return calculateCompoundInterestFV(principalAmount, annualInterestRate_Decimal, numberOfYears);

            default:
                return null;
        }
    }

    private BigDecimal calculateSimpleInterest(
            BigDecimal principalAmount,
            BigDecimal annualInterestRate_Decimal,
            BigDecimal numberOfYears
    ) {

        return principalAmount.multiply(annualInterestRate_Decimal).multiply(numberOfYears).setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal calculateSimpleInterestFV(
            BigDecimal principalAmount,
            BigDecimal annualInterestRate_Decimal,
            BigDecimal numberOfYears
    ) {

        BigDecimal calculatedInterest = calculateSimpleInterest(principalAmount, annualInterestRate_Decimal, numberOfYears);

        return principalAmount.add(calculatedInterest).setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal calculateCompoundInterest(
            BigDecimal principalAmount,
            BigDecimal annualInterestRate_Decimal,
            BigDecimal numberOfYears
    ) {

        BigDecimal calculatedFutureValue = calculateCompoundInterestFV(principalAmount, annualInterestRate_Decimal, numberOfYears);

        return calculatedFutureValue.subtract(principalAmount).setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal calculateCompoundInterestFV(
            BigDecimal principalAmount,
            BigDecimal annualInterestRate_Decimal,
            BigDecimal numberOfYears
    ) {

        BigDecimal numberOfTimesCoumpoundedPerYear = new BigDecimal("4.0");

        BigDecimal fractionInParenthesis = annualInterestRate_Decimal.divide(numberOfTimesCoumpoundedPerYear, MathContext.DECIMAL128);
        BigDecimal valueInParenthesis = BigDecimal.ONE.add(fractionInParenthesis);

        double numberOfTimesCoumpoundedPerYear_Double = numberOfTimesCoumpoundedPerYear.doubleValue();
        double numberOfYears_Double = numberOfYears.doubleValue();
        double valueInParenthesis_Double = valueInParenthesis.doubleValue();

        double toBeMultiplied = Math.pow(valueInParenthesis_Double, (numberOfTimesCoumpoundedPerYear_Double * numberOfYears_Double));
        BigDecimal toBeMultiplied_BigDecimal = BigDecimal.valueOf(toBeMultiplied);

        BigDecimal futureValue = principalAmount.multiply(toBeMultiplied_BigDecimal).setScale(2, RoundingMode.HALF_UP);

        return futureValue;
    }

    public BigDecimal calculateOutstandingBalance(
            BigDecimal principalAmount,
            String interestType,
            BigDecimal annualInterestRate,
            BigDecimal numberOfYears,
            BigDecimal paymentSum
    ) {


        BigDecimal futureValue = calculateFutureValue(principalAmount, interestType, annualInterestRate, numberOfYears);

        return futureValue.subtract(paymentSum);
    }

    public BigDecimal calculateMonthlyInstallments(BigDecimal futureValue, BigDecimal numberOfYears) {
        BigDecimal numberOfMonths = numberOfYears.multiply(new BigDecimal("12.0"));

        return futureValue.divide(numberOfMonths, 2, RoundingMode.HALF_UP);
    }
}
