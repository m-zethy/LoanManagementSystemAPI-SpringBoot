package com.loanmanagement.api.repository;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.LoanResponse;


// IMPORT JAVA LIBARARY ===== //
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

        String sql = "SELECT * FROM borrowers";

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

        String sql = "SELECT * FROM borrowers WHERE borrowerID = ?";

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
    public Integer insertLoan(LoanResponse loanResponse) {

        String sql = """
                INSERT INTO loans(
                    loanBorrowerId,
                    loanPrincipalAmount,
                    loanInterestType,
                    loanInterestRate,
                    loanNumberInYears,
                    loanStatus
                ) VALUES (?, ?, ?, ?, ?, ?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {

            PreparedStatement pstmt = connection.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS
            );

            pstmt.setInt(1, loanResponse.getLoanBorrowerId());
            pstmt.setBigDecimal(2, loanResponse.getLoanPrincipalAmount());
            pstmt.setString(3, loanResponse.getLoanInterestType());
            pstmt.setBigDecimal(4, loanResponse.getLoanInterestRate());
            pstmt.setBigDecimal(5, loanResponse.getLoanNumberInYears());
            pstmt.setString(6, loanResponse.getLoanStatus());

            return pstmt;
        }, keyHolder);

        return keyHolder.getKey().intValue();
    }

    @Override
    public Integer updateLoan(LoanResponse loanResponse, Integer loanId) {

        String sql = """
                UPDATE loans
                SET loanBorrowerID = ?,
                    loanPrincipalAmount = ?,
                    loanInterestType = ?,
                    loanInterestRate = ?,
                    loanNumberInYears = ?,
                    loanStatus = ?,
                    loanLatestUpdate = CURRENT_TIMESTAMP
                WHERE loanID = ?                        
                """;

        return jdbcTemplate.update(
                sql,
                loanResponse.getLoanBorrowerId(),
                loanResponse.getLoanPrincipalAmount(),
                loanResponse.getLoanInterestType(),
                loanResponse.getLoanInterestRate(),
                loanResponse.getLoanNumberInYears(),
                loanResponse.getLoanStatus(),
                loanId
        );
    }

    @Override
    public Integer patchLoan(LoanResponse loanResponse, Integer loanId) {

        List<String> chosenFields = new ArrayList<>();
        List<Object> valuesParameters = new ArrayList<>();

        if (loanResponse.getLoanBorrowerId() != null) {

            chosenFields.add("loanBorrowerID = ?");
            valuesParameters.add(loanResponse.getLoanBorrowerId());
        }

        if (loanResponse.getLoanPrincipalAmount() != null) {

            chosenFields.add("loanPrincipalAmount = ?");
            valuesParameters.add(loanResponse.getLoanPrincipalAmount());
        }

        if (loanResponse.getLoanInterestType() != null) {

            chosenFields.add("loanInterestType = ?");
            valuesParameters.add(loanResponse.getLoanInterestType());
        }

        if (loanResponse.getLoanInterestRate() != null) {

            chosenFields.add("loanInterestRate = ?");
            valuesParameters.add(loanResponse.getLoanInterestRate());
        }

        if (loanResponse.getLoanNumberInYears() != null) {

            chosenFields.add("loanNumberInYears");
            valuesParameters.add(loanResponse.getLoanNumberInYears());
        }

        if (loanResponse.getLoanStatus() != null) {

            chosenFields.add("loanStatus = ?");
            valuesParameters.add(loanResponse.getLoanStatus());
        }

        if (chosenFields.isEmpty()) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No fields provided for the update.");
        }

        chosenFields.add("loanLatestUpdate = CURRENT_TIMESTAMP");
        valuesParameters.add(loanId);

        String placeholder = String.join(", ", chosenFields);

        String sql = """
                UPDATES loans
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
