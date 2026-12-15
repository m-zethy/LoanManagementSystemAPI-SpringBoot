package com.loanmanagement.api.repository;


// IMPORT JAVA LIBRARY ===== //
import java.util.Collection;
import java.util.List;
import java.util.ArrayList;


// IMPORT SQL LIBRARY ===== //
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;


// IMPORT SPRING LIBRARY ===== //
import com.loanmanagement.api.dto.BorrowerResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;


// MAIN CLASS ===== //
@Repository
public class BorrowerRepositoryImp implements BorrowerRepository {

    private final JdbcTemplate jdbcTemplate;

    public BorrowerRepositoryImp(JdbcTemplate jdbcTemplate) {

        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<BorrowerResponse> getAllBorrowers() {

        String sql = "SELECT * FROM borrowers";

        List<BorrowerResponse> allBorrowers = jdbcTemplate.query(
                sql,
                (rs, _) -> {

                    return new BorrowerResponse(
                            rs.getInt("borrowerID"),
                            rs.getString("borrowerName"),
                            rs.getDate("borrowerBirthday").toLocalDate(),
                            rs.getString("borrowerGender").charAt(0),
                            rs.getString("borrowerAddress"),
                            rs.getString("borrowerPhoneNo"),
                            rs.getString("borrowerEmailAddress"),
                            rs.getString("borrowerStatus"),
                            rs.getTimestamp("borrowerDateOfCreation").toLocalDateTime(),
                            rs.getTimestamp("borrowerLatestUpdate").toLocalDateTime()
                    );
                }
        );

        return allBorrowers;
    }

    @Override
    public BorrowerResponse getBorrowerById(Integer borrowerId) {

        String sql = "SELECT * FROM borrowers WHERE borrowerID = ?";

        BorrowerResponse borrower = jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> {

                    return new BorrowerResponse(
                            rs.getInt("borrowerID"),
                            rs.getString("borrowerName"),
                            rs.getDate("borrowerBirthday").toLocalDate(),
                            rs.getString("borrowerGender").charAt(0),
                            rs.getString("borrowerAddress"),
                            rs.getString("borrowerPhoneNo"),
                            rs.getString("borrowerEmailAddress"),
                            rs.getString("borrowerStatus"),
                            rs.getTimestamp("borrowerDateOfCreation").toLocalDateTime(),
                            rs.getTimestamp("borrowerLatestUpdate").toLocalDateTime()
                    );
                },
                borrowerId
        );

        return borrower;
    }

    @Override
    public Integer insertBorrower(BorrowerResponse borrowerResponse) {

        String sql = """
                INSERT INTO borrowers(
                    borrowerName,
                    borrowerBirthday,
                    borrowerGender,
                    borrowerAddress,
                    borrowerPhoneNo,
                    borrowerEmailAddress,
                    borrowerStatus                  
                ) VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {

            PreparedStatement pstmt = connection.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS
            );

            pstmt.setString(1, borrowerResponse.getBorrowerName());
            pstmt.setDate(2, Date.valueOf(borrowerResponse.getBorrowerBirthday()));
            pstmt.setString(3, borrowerResponse.getBorrowerGender().toString());
            pstmt.setString(4, borrowerResponse.getBorrowerAddress());
            pstmt.setString(5, borrowerResponse.getBorrowerPhoneNo());
            pstmt.setString(6, borrowerResponse.getBorrowerEmailAddress());
            pstmt.setString(7, borrowerResponse.getBorrowerStatus());

            return pstmt;
        }, keyHolder);

        return keyHolder.getKey().intValue();
    }

    @Override
    public Integer updateBorrower(BorrowerResponse borrowerResponse, Integer borrowerId) {

        String sql = """
                UPDATE borrowers
                SET borrowerName = ?,
                    borrowerBirthday = ?,
                    borrowerGender = ?,
                    borrowerAddress = ?,
                    borrowerPhoneNo = ?,
                    borrowerEmailAddress = ?,
                    borrowerStatus = ?
                WHERE borrowerID = ?    
                """;

        return jdbcTemplate.update(
                sql,
                borrowerResponse.getBorrowerName(),
                Date.valueOf(borrowerResponse.getBorrowerBirthday()),
                borrowerResponse.getBorrowerGender(),
                borrowerResponse.getBorrowerAddress(),
                borrowerResponse.getBorrowerPhoneNo(),
                borrowerResponse.getBorrowerEmailAddress(),
                borrowerResponse.getBorrowerStatus(),
                borrowerId
        );
    }

    @Override
    public Integer patchBorrower(BorrowerResponse borrowerResponse, Integer borrowerId) {

        List<String> chosenFields = new ArrayList<>();
        List<Object> valuesParameters = new ArrayList<>();

        if (borrowerResponse.getBorrowerName() != null) {

            chosenFields.add("borrowerName = ?");
            valuesParameters.add(borrowerResponse.getBorrowerName());
        }

        if (borrowerResponse.getBorrowerBirthday() != null) {

            chosenFields.add("borrowerBirthday = ?");
            valuesParameters.add(Date.valueOf(borrowerResponse.getBorrowerBirthday()));
        }

        if (borrowerResponse.getBorrowerGender() != null) {

            chosenFields.add("borrowerGender = ?");
            valuesParameters.add(borrowerResponse.getBorrowerGender());
        }

        if (borrowerResponse.getBorrowerAddress() != null) {

            chosenFields.add("borrowerAddress = ?");
            valuesParameters.add(borrowerResponse.getBorrowerAddress());
        }

        if (borrowerResponse.getBorrowerPhoneNo() != null) {

            chosenFields.add("borrowerPhoneNo = ?");
            valuesParameters.add(borrowerResponse.getBorrowerPhoneNo());
        }

        if (borrowerResponse.getBorrowerEmailAddress() != null) {

            chosenFields.add("borrowerEmailAddress = ?");
            valuesParameters.add(borrowerResponse.getBorrowerEmailAddress());
        }

        if (borrowerResponse.getBorrowerStatus() != null) {

            chosenFields.add("borrowerStatus = ?");
            valuesParameters.add(borrowerResponse.getBorrowerStatus());
        }

        if (chosenFields.isEmpty()) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No fields provided for the update.");
        }

        valuesParameters.add(borrowerId);

        String placeholder = String.join(", ", chosenFields);

        String sql = """
                UPDATE borrowers
                SET %s
                WHERE borrowerId = ?
                """.formatted(placeholder);

        return jdbcTemplate.update(sql, valuesParameters.toArray());
    }

    @Override
    public Integer deleteBorrower(Integer borrowerId) {

        String sql = """
                DELETE FROM borrowers
                WHERE borrowerID = ?
                """;

        return jdbcTemplate.update(sql, borrowerId);
    }
}
