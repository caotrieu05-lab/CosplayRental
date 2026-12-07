package com.example.CosplayRental.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.CosplayRental.dto.LoginDTO;
import com.example.CosplayRental.model.UserAccount;
import com.example.CosplayRental.model.UserSession;
import com.example.CosplayRental.service.LoginService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller 
public class LoginController {
    
    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    //hien thi trang login
    @GetMapping ("/login")
    public String showLoginPage(Model model, HttpSession session){
        if (session.getAttribute("loggedInUser") != null) {
            return "redirect:/";
        }

        model.addAttribute("loginDTO", new LoginDTO());
        return "login";
    }

    @PostMapping ("/login")
    public String login (
        @Valid @ModelAttribute ("loginDTO") LoginDTO loginDTO,
        BindingResult bindingResult,
        Model model,
        HttpSession session){

            if (bindingResult.hasErrors()) {
                return "login";
            }

            Optional<UserAccount> result = loginService.login(loginDTO);
            if (result.isEmpty()) {
                model.addAttribute("message", "Invalid username or password");
                return "login";
            }

            UserAccount account = result.get();

            UserSession userSession = new UserSession(account.getUserId(), account.getUsername(), account.getFullName(), account.getRole());
            session.setAttribute("loggedInUser", userSession);
            return "redirect:/";

    }

    @PostMapping ("/logout")
    public String logout (HttpSession session){
        session.invalidate();
        return "redirect:/";
    }
}
