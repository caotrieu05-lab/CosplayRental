package com.example.CosplayRental.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import com.example.CosplayRental.model.UserAccount;

@Repository 
public class UserRepository {
    
    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    // ktra xem username da ton tai chua
    public boolean existsByUsername (String username){
        String sql = """
        Select Count(*)
        From Users
        Where username = ?
        """;

        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, username);

        return count != null && count > 0;
    }

    // ktra password da ton tai ch
    public boolean existsByEmail (String email){
        String sql = """
        Select Count(*)
        From Users
        Where username = ?
        """;

        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, email);

        return count != null && count > 0;
    }

    //luu tai khoan moi vao database
    public int saveUser(String username, String encodedpassowrd, String fullName, String email){
         String sql = """
                INSERT INTO Users (username, password, fullName, email)
                VALUES (?, ?, ?, ?)
                """;
        return jdbcTemplate.update(sql, username, encodedpassowrd, fullName, email);
    }

    public Optional<UserAccount> findByUsername (String username){
        String sql = """
        SELECT userId, username, password, fullName, email, role, status
        FROM Users
        WHERE username = ?
        """;

    List<UserAccount> accounts = jdbcTemplate.query(
        sql,
        (rs, rowNum) -> new UserAccount(
            rs.getInt("userId"),
            rs.getString("username"),
            rs.getString("password"),
            rs.getNString("fullName"),
            rs.getString("email"),
            rs.getString("role"),
            rs.getBoolean("status")
        ),
        username
    );

    return accounts.stream().findFirst();
    }
}
