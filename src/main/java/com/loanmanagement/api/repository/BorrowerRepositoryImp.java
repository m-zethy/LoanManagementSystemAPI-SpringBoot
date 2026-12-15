package com.loanmanagement.api.repository;


// IMPORT JAVA LIBRARY ===== //
import java.util.List;


// IMPORT SPRING LIBRARY ===== //
import com.loanmanagement.api.dto.BorrowerResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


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
}
