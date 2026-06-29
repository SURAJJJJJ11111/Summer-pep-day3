package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.login;
import com.example.demo.repo.MyReop;

@Controller
public class logincontroller {

    @Autowired
    private MyReop repo;

    @GetMapping("/login")
    public String showLoginPage() {
        return "Login";
    }

    @PostMapping("/login")
    public String handleLogin(
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        login user = repo.findByUsernameAndPassword(username, password);

        if (user != null) {
            model.addAttribute("username", user.getUsername());
            return "Welcome";
        } else {
            model.addAttribute("error", "Invalid Username or Password");
            return "Login";
        }
    }
}