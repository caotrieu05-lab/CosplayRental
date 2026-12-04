package com.example.CosplayRental.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.CosplayRental.dto.RegistrationDTO;
import com.example.CosplayRental.repository.UserRepository;

@Service 
public class RegisterService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // xu ly dang ky tai khoan
    // ktra mat khau co giong nhau k, user va email da ton tai ch
    public String register(RegistrationDTO registerDTO) {

        if (!registerDTO.getPassword()
                .equals(registerDTO.getConfirmPassword())) {

            return "PASSWORD_MISMATCH";
        }

        if (userRepository.existsByUsername(
                registerDTO.getUsername())) {
            return "USERNAME_EXISTS";
        }

        if (userRepository.existsByEmail(registerDTO.getEmail())) {
            return "EMAIL_EXISTS";
        }

        String encodedPassword = passwordEncoder.encode(registerDTO.getPassword());

        int results = userRepository.saveUser(registerDTO.getUsername(), encodedPassword, registerDTO.getFullName(), registerDTO.getEmail());

        if (results > 0) {
            return "SUCCESS";
        }

        return "FAILIED";
    }
}
