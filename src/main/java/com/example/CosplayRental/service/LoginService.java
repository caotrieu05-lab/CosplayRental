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

    public String login(LoginDTO loginDTO){
        Optional<UserAccount> result = userRepository.findByUsername(loginDTO.getUsername());
        if (result.isEmpty()) {
            return "INVALID_CREDENTIALS";
        }

        UserAccount account = result.get();

        if (account.isStatus()) {
            return "ACCOUNT_DISABLED";
        }

        boolean isPasswordCorrect = passwordEncoder.matches(
        loginDTO.getPassword(),
        account.getPassword()
        );
            if (!isPasswordCorrect) {
                return "INVALID_CREDENTIALS";
            }
        
        return "SUCCESS";
    }
    
}
