package com.example.CosplayRental.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.CosplayRental.dto.RegistrationDTO;
import com.example.CosplayRental.service.RegisterService;

import jakarta.validation.Valid;


@Controller 
public class RegistrationController {

    private final RegisterService registerService;

    public RegistrationController(RegisterService registerService) {
        this.registerService = registerService;
    }

    // hien thi trang dang ky
    @GetMapping("/register")
    public String showRegisterForm(Model model) {

        model.addAttribute(
                "registrationDTO",
                new RegistrationDTO()
        );

        return "register";
    }

    // xu ly du lieu nguoi dung nhap
    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("registrationDTO") RegistrationDTO registerDTO, 
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "register";
        }

        String result = registerService.register(registerDTO);

        switch (result) {
            case "PASSWORD_MISMATCH":
                bindingResult.rejectValue("confirmPassword", "password.mismatch", "Password do not match");
                return "register";
                
            case "USERNAME_EXISTS":
                bindingResult.rejectValue("username", "username.exists", "Username already exists");
                return "register";
            case "EMAIL_EXISTS":
                bindingResult.rejectValue("email", "email.exists", "Email already exists");
                return "register";
            case "SUCCESS":
                model.addAttribute("message", "Registration successful");
                return "register";
            default:
                model.addAttribute("message","Registration failed. Please try again");

        }
        return "register";
    }
}
