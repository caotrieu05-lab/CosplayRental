package com.example.CosplayRental.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.CosplayRental.dto.RegistrationDTO;
import com.example.CosplayRental.model.UserAccount;
import com.example.CosplayRental.repository.UserRepository;


@Service 
public class RegisterService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    

    public RegisterService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String register(RegistrationDTO registerDTO){

        // ktra mat khau voi xac minh mk
        if (!registerDTO.getPassword().equals(registerDTO.getConfirmPassword())) {
            return "PASSWORD_MISMATCH";
        }
        // check username ton tai
        if (userRepository.existsByUsername(registerDTO.getUsername())) {
            return "USERNAME_EXISTS";
        }
        // check dung form email
        if (userRepository.existsByEmail(
                registerDTO.getEmail())) {

            return "EMAIL_EXISTS";
        }
        // ma hoa password
        String encodedPassword = passwordEncoder.encode(registerDTO.getPassword());

        // create account
        UserAccount user = new UserAccount();
        user.setUsername(registerDTO.getUsername());
        user.setPassword(encodedPassword);
        user.setFullName(registerDTO.getFullName());
        user.setEmail(registerDTO.getEmail());
        user.setRole("CUSTOMER");
        user.setStatus(true);

        // save in database
        userRepository.save(user);

        return "SUCCESS";
        
    }
    
}
