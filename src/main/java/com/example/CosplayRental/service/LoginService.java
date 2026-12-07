package com.example.CosplayRental.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.CosplayRental.dto.LoginDTO;
import com.example.CosplayRental.model.UserAccount;
import com.example.CosplayRental.repository.UserRepository;

@Service 
public class LoginService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<UserAccount> login (LoginDTO loginDTO){

        Optional<UserAccount> result = userRepository.findByUsername(loginDTO.getUsername());

        if (result.isEmpty()) {
            return Optional.empty();
        }

        UserAccount account = result.get();

        // ktra tai khoan bi khoa k
        if (!account.isStatus()) {
            return Optional.empty();
        }
        // check password user nhap vs trong database
        boolean isPasswordCorrect = passwordEncoder.matches(loginDTO.getPassword(), account.getPassword());

        if (!isPasswordCorrect) {
            return Optional.empty();
        }

        return Optional.of(account);
    }
    
}
