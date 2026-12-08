package com.example.CosplayRental.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CosplayRental.model.UserAccount;

@Repository
public interface UserRepository extends JpaRepository<UserAccount, Integer> {

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    Optional<UserAccount> findByUsername(String username);
}