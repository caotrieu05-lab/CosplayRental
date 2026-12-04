package com.example.CosplayRental.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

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
}
