package com.example.CosplayRental.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("systemName", "Cosplay Rental");
        model.addAttribute("manager", "Admin");
        model.addAttribute("totalCostumes", 25);
        return "home";
    }

    @GetMapping("/search")
    public String search(
            @RequestParam("keyword") String keyword,
            Model model) {
        model.addAttribute("searchKeyword", keyword);
        return "home";
    }

    @GetMapping ("/costumes/{id}")// dung de lay gia tri tu mot bien nam trong  url
    public String costmeDetail(@PathVariable ("id") int id, Model model){
        model.addAttribute("costumeId", id);
        return "costume-detail";
    }
}