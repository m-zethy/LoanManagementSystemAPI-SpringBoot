package com.loanmanagement.api.repository;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.PaymentResponse;


// IMPORT SQL LIBRARY ===== //
import java.sql.PreparedStatement;
import java.sql.Statement;


// IMPORT JAVA LIBRARY ===== //
import java.util.ArrayList;
import java.util.List;


// IMPORT SPRING LIBRARY ===== //
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;


// MAIN CLASS ===== //
@Repository
public class PaymentRepositoryImp implements PaymentRepository {

    private final JdbcTemplate jdbcTemplate;

    public PaymentRepositoryImp(JdbcTemplate jdbcTemplate) {

        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<PaymentResponse> getAllPayments() {

        String sql = "SELECT * FROM payments";

        List<PaymentResponse> allPayments = jdbcTemplate.query(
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
                }
        );

        return allPayments;
    }

    @Override
    public PaymentResponse getPaymentById(Integer paymentId) {

        String sql = "SELECT * FROM payments WHERE paymentID = ?";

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
                paymentId
        );

        return payment;
    }

    @Override
    public Integer insertPayment(PaymentResponse paymentResponse) {

        String sql = """
                INSERT INTO payments(
                    paymentTitle,
                    paymentLoanID,
                    paymentAmount,
                    paymentMethod
                ) VALUES (?, ?, ?, ?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {

            PreparedStatement pstmt = connection.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS
            );

            pstmt.setString(1, paymentResponse.getPaymentTitle());
            pstmt.setInt(2, paymentResponse.getPaymentLoanId());
            pstmt.setBigDecimal(3, paymentResponse.getPaymentAmount());
            pstmt.setString(4, paymentResponse.getPaymentMethod());

            return pstmt;
        }, keyHolder);

        return keyHolder.getKey().intValue();
    }

    @Override
    public Integer updatePayment(PaymentResponse paymentResponse, Integer paymentId) {

        String sql = """
                UPDATE payments
                SET paymentTitle = ?,
                    paymentLoanID = ?,
                    paymentAmount = ?,
                    paymentMethod = ?,
                    paymentLatest = CURRENT_TIMESTAMP
                WHERE paymentID = ?    
                """;

        return jdbcTemplate.update(
                sql,
                paymentResponse.getPaymentTitle(),
                paymentResponse.getPaymentLoanId(),
                paymentResponse.getPaymentAmount(),
                paymentResponse.getPaymentMethod(),
                paymentId
        );
    }

    @Override
    public Integer patchPayment(PaymentResponse paymentResponse, Integer paymentId) {

        List<String> chosenFields = new ArrayList<>();
        List<Object> valuesParameters = new ArrayList<>();

        if (paymentResponse.getPaymentTitle() != null) {

            chosenFields.add("paymentTitle = ?");
            valuesParameters.add(paymentResponse.getPaymentTitle());
        }

        if (paymentResponse.getPaymentLoanId() != null) {

            chosenFields.add("paymentLoanId = ?");
            valuesParameters.add(paymentResponse.getPaymentLoanId());
        }

        if (paymentResponse.getPaymentAmount() != null) {

            chosenFields.add("paymentAmount = ?");
            valuesParameters.add(paymentResponse.getPaymentAmount());
        }

        if (paymentResponse.getPaymentMethod() != null) {

            chosenFields.add("paymentMethod = ?");
            valuesParameters.add(paymentResponse.getPaymentMethod());
        }

        if (chosenFields.isEmpty()) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No fields provided for the update.");
        }

        chosenFields.add("paymentLatestUpdate = CURRENT_TIMESTAMP");
        valuesParameters.add(paymentId);

        String placeholder = String.join(", ", chosenFields);

        String sql = """
                UPDATE payments
                SET %s
                WHERE paymentID = ?
                """.formatted(placeholder);

        return jdbcTemplate.update(sql, valuesParameters.toArray());
    }

    @Override
    public Integer deletePayment(Integer paymentId) {

        String sql = """
                DELETE FROM payments
                WHERE paymentID = ?
                """;

        return jdbcTemplate.update(sql, paymentId);
    }
}
