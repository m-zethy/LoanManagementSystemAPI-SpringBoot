package com.loanmanagement.api.repository;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// IMPORT SQL LIBRARY ===== //
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;


// IMPORT SPRING LIBRARY ===== //
import com.loanmanagement.api.dto.BorrowerResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;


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
            pstmt.setString(3, borrowerResponse.getBorrowerGender());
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
}
