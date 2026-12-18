package com.loanmanagement.api.repository;


// IMPORT PACKAGES ===== //
import com.loanmanagement.api.dto.BorrowerPostRequest;
import com.loanmanagement.api.dto.BorrowerPutRequest;
import com.loanmanagement.api.dto.BorrowerPatchRequest;
import com.loanmanagement.api.dto.BorrowerResponse;


// IMPORT JAVA LIBRARY ===== //
import java.util.Collection;
import java.util.List;
import java.util.ArrayList;


// IMPORT SQL LIBRARY ===== //
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;


// IMPORT SPRING LIBRARY ===== //
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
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
    public Integer insertBorrower(BorrowerPostRequest borrowerRequest) {

        String sql = """
                INSERT INTO borrowers(
                    borrowerName,
                    borrowerBirthday,
                    borrowerGender,
                    borrowerAddress,
                    borrowerPhoneNo,
                    borrowerEmailAddress                  
                ) VALUES (?, ?, ?, ?, ?, ?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {

            PreparedStatement pstmt = connection.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS
            );

            pstmt.setString(1, borrowerRequest.getBorrowerName());
            pstmt.setDate(2, Date.valueOf(borrowerRequest.getBorrowerBirthday()));
            pstmt.setString(3, borrowerRequest.getBorrowerGender().toString());
            pstmt.setString(4, borrowerRequest.getBorrowerAddress());
            pstmt.setString(5, borrowerRequest.getBorrowerPhoneNo());
            pstmt.setString(6, borrowerRequest.getBorrowerEmailAddress());

            return pstmt;
        }, keyHolder);

        return keyHolder.getKey().intValue();
    }

    @Override
    public Integer updateBorrower(BorrowerPutRequest borrowerRequest, Integer borrowerId) {

        String sql = """
                UPDATE borrowers
                SET borrowerName = ?,
                    borrowerBirthday = ?,
                    borrowerGender = ?,
                    borrowerAddress = ?,
                    borrowerPhoneNo = ?,
                    borrowerEmailAddress = ?,
                    borrowerLatestUpdate = CURRENT_TIMESTAMP
                WHERE borrowerID = ?    
                """;

        return jdbcTemplate.update(
                sql,
                borrowerRequest.getBorrowerName(),
                Date.valueOf(borrowerRequest.getBorrowerBirthday()),
                borrowerRequest.getBorrowerGender(),
                borrowerRequest.getBorrowerAddress(),
                borrowerRequest.getBorrowerPhoneNo(),
                borrowerRequest.getBorrowerEmailAddress(),
                borrowerId
        );
    }

    @Override
    public Integer patchBorrower(BorrowerPatchRequest borrowerRequest, Integer borrowerId) {

        List<String> chosenFields = new ArrayList<>();
        List<Object> valuesParameters = new ArrayList<>();

        if (borrowerRequest.getBorrowerName() != null) {

            chosenFields.add("borrowerName = ?");
            valuesParameters.add(borrowerRequest.getBorrowerName());
        }

        if (borrowerRequest.getBorrowerBirthday() != null) {

            chosenFields.add("borrowerBirthday = ?");
            valuesParameters.add(Date.valueOf(borrowerRequest.getBorrowerBirthday()));
        }

        if (borrowerRequest.getBorrowerGender() != null) {

            chosenFields.add("borrowerGender = ?");
            valuesParameters.add(borrowerRequest.getBorrowerGender());
        }

        if (borrowerRequest.getBorrowerAddress() != null) {

            chosenFields.add("borrowerAddress = ?");
            valuesParameters.add(borrowerRequest.getBorrowerAddress());
        }

        if (borrowerRequest.getBorrowerPhoneNo() != null) {

            chosenFields.add("borrowerPhoneNo = ?");
            valuesParameters.add(borrowerRequest.getBorrowerPhoneNo());
        }

        if (borrowerRequest.getBorrowerEmailAddress() != null) {

            chosenFields.add("borrowerEmailAddress = ?");
            valuesParameters.add(borrowerRequest.getBorrowerEmailAddress());
        }

        if (borrowerRequest.getBorrowerStatus() != null) {

            chosenFields.add("borrowerStatus = ?");
            valuesParameters.add(borrowerRequest.getBorrowerStatus());
        }

        if (chosenFields.isEmpty()) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No fields provided for the update.");
        }

        chosenFields.add("borrowerLatestUpdate = CURRENT_TIMESTAMP");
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
