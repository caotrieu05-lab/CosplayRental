package com.example.CosplayRental.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegistrationDTO {

    @NotBlank (message = "User cannot be empty")
    @Size (min = 4, max = 50, message = "Username must be 4-50 characters")
    private String username;

    @NotBlank (message = "Password cannot be empty")
    @Size (min = 6, max = 100, message = "Password must be 6-100 characters")
    private String password;

    @NotBlank (message = "Please confirm your password")
    private String confirmPassword;

    @NotBlank (message = "Full Name cannot be empty")
    @Size (max = 100, message = "Full Name is too long")
    private String fullName;

    @NotBlank (message = "Email cannot be empty")
    @Email (message = "Email cannot be")
    private String email;
    
    public RegistrationDTO() {
    }

    public RegistrationDTO(String username, String password, String confirmPassword, String fullName, String email) {
        this.username = username;
        this.password = password;
        this.confirmPassword = confirmPassword;
        this.fullName = fullName;
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    
}
