package com.loanmanagement.api.repository;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.*;


// IMPORT JAVA LIBARARY ===== //
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


// IMPORT SQL LIBRARY ===== //
import java.sql.PreparedStatement;
import java.sql.Statement;


// IMPORT SPRING LIBRARY ===== //
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;


// MAIN CLASS ===== //
@Repository
public class LoanRepositoryImp implements LoanRepository {

    private final JdbcTemplate jdbcTemplate;

    public LoanRepositoryImp(JdbcTemplate jdbcTemplate) {

        this.jdbcTemplate = jdbcTemplate;
    }


    @Override
    public List<LoanResponse> getAllLoans() {

        String sql = "SELECT * FROM loans";

        List<LoanResponse> allLoans = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {

                    return new LoanResponse(
                            rs.getInt("loanID"),
                            rs.getInt("loanBorrowerID"),
                            rs.getBigDecimal("loanPrincipalAmount"),
                            rs.getString("loanInterestType"),
                            rs.getBigDecimal("loanInterestRate"),
                            rs.getBigDecimal("loanNumberInYears"),
                            rs.getString("loanStatus"),
                            rs.getTimestamp("loanDateOfCreation").toLocalDateTime(),
                            rs.getTimestamp("loanLatestUpdate").toLocalDateTime()
                    );
                }
        );

        return allLoans;
    }

    @Override
    public LoanResponse getLoanById(Integer loanId) {

        String sql = "SELECT * FROM loans WHERE loanID = ?";

        LoanResponse loan = jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> {

                    return new LoanResponse(
                            rs.getInt("loanID"),
                            rs.getInt("loanBorrowerID"),
                            rs.getBigDecimal("loanPrincipalAmount"),
                            rs.getString("loanInterestType"),
                            rs.getBigDecimal("loanInterestRate"),
                            rs.getBigDecimal("loanNumberInYears"),
                            rs.getString("loanStatus"),
                            rs.getTimestamp("loanDateOfCreation").toLocalDateTime(),
                            rs.getTimestamp("loanLatestUpdate").toLocalDateTime()
                    );
                },
                loanId
        );

        return loan;
    }

    @Override
    public List<PaymentResponse> getAllPaymentsByLoan(Integer loanId) {

        String sql = "SELECT * FROM payments WHERE paymentLoanID = ?";

        List<PaymentResponse> allPaymentsByLoan = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> {

                    return new PaymentResponse(
                            rs.getInt("paymentID"),
                            rs.getString("paymentTitle"),
                            rs.getInt("paymentLoanId"),
                            rs.getBigDecimal("paymentAmount"),
                            rs.getString("paymentMethod"),
                            rs.getTimestamp("paymentDateOfCreation").toLocalDateTime(),
                            rs.getTimestamp("paymentLatestUpdate").toLocalDateTime()
                    );
                },
                loanId
        );

        return allPaymentsByLoan;
    }

    @Override
    public PaymentResponse getPaymentByLoan(Integer loanId, Integer paymentId) {

        String sql = """
                SELECT p.*
                FROM payments AS p
                INNER JOIN loans AS l
                    ON p.paymentLoanID = l.loanID
                WHERE l.loanID = ?
                    AND p.paymentID = ?    
                """;

        PaymentResponse payment = jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> {

                    return new PaymentResponse(
                            rs.getInt("paymentID"),
                            rs.getString("paymentTitle"),
                            rs.getInt("paymentLoanId"),
                            rs.getBigDecimal("paymentAmount"),
                            rs.getString("paymentMethod"),
                            rs.getTimestamp("paymentDateOfCreation").toLocalDateTime(),
                            rs.getTimestamp("paymentLatestUpdate").toLocalDateTime()
                    );
                },
                loanId,
                paymentId
        );

        return payment;
    }

    @Override
    public Integer insertLoan(LoanPostRequest loanRequest) {

        String sql = """
            INSERT INTO loans(
                loanBorrowerID,
                loanPrincipalAmount,
                loanInterestType,
                loanInterestRate,
                loanNumberInYears
            ) VALUES (?, ?, ?, ?, ?)
            """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {

            PreparedStatement pstmt = connection.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS
            );

            pstmt.setInt(1, loanRequest.getLoanBorrowerId());
            pstmt.setBigDecimal(2, loanRequest.getLoanPrincipalAmount());
            pstmt.setString(3, loanRequest.getLoanInterestType());
            pstmt.setBigDecimal(4, loanRequest.getLoanInterestRate());
            pstmt.setBigDecimal(5, loanRequest.getLoanNumberInYears());

            return pstmt;

        }, keyHolder);

        Number generatedKey = keyHolder.getKey();

        if (generatedKey == null) {
            throw new IllegalStateException("Failed to retrieve generated loan ID.");
        }

        return generatedKey.intValue();
    }

    @Override
    public Integer updateLoan(LoanPutRequest loanRequest, Integer loanId) {

        String sql = """
                UPDATE loans
                SET loanBorrowerID = ?,
                    loanPrincipalAmount = ?,
                    loanInterestType = ?,
                    loanInterestRate = ?,
                    loanNumberInYears = ?,
                    loanLatestUpdate = CURRENT_TIMESTAMP
                WHERE loanID = ?                        
                """;

        return jdbcTemplate.update(
                sql,
                loanRequest.getLoanBorrowerId(),
                loanRequest.getLoanPrincipalAmount(),
                loanRequest.getLoanInterestType(),
                loanRequest.getLoanInterestRate(),
                loanRequest.getLoanNumberInYears(),
                loanId
        );
    }

    @Override
    public Integer patchLoan(LoanPatchRequest loanRequest, Integer loanId) {

        List<String> chosenFields = new ArrayList<>();
        List<Object> valuesParameters = new ArrayList<>();

        if (loanRequest.getLoanBorrowerId() != null) {

            chosenFields.add("loanBorrowerID = ?");
            valuesParameters.add(loanRequest.getLoanBorrowerId());
        }

        if (loanRequest.getLoanPrincipalAmount() != null) {

            chosenFields.add("loanPrincipalAmount = ?");
            valuesParameters.add(loanRequest.getLoanPrincipalAmount());
        }

        if (loanRequest.getLoanInterestType() != null) {

            chosenFields.add("loanInterestType = ?");
            valuesParameters.add(loanRequest.getLoanInterestType());
        }

        if (loanRequest.getLoanInterestRate() != null) {

            chosenFields.add("loanInterestRate = ?");
            valuesParameters.add(loanRequest.getLoanInterestRate());
        }

        if (loanRequest.getLoanNumberInYears() != null) {

            chosenFields.add("loanNumberInYears = ?");
            valuesParameters.add(loanRequest.getLoanNumberInYears());
        }

        if (loanRequest.getLoanStatus() != null) {

            chosenFields.add("loanStatus = ?");
            valuesParameters.add(loanRequest.getLoanStatus());
        }

        if (chosenFields.isEmpty()) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No fields provided for the update.");
        }

        chosenFields.add("loanLatestUpdate = CURRENT_TIMESTAMP");
        valuesParameters.add(loanId);

        String placeholder = String.join(", ", chosenFields);

        String sql = """
                UPDATE loans
                SET %s
                WHERE loanID = ?
                """.formatted(placeholder);

        return jdbcTemplate.update(sql, valuesParameters.toArray());
    }

    @Override
    public Integer deleteLoan(Integer loanId) {

        String sql = """
                DELETE FROM loans
                WHERE loanID = ?
                """;

        return jdbcTemplate.update(sql, loanId);
    }
}
