package com.example.demospringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // menuju login.html (Thymeleaf)
    }

    @PostMapping("/login")
    public String loginAction(String username, String password, HttpSession session) {

        // Hardcode contoh (boleh diganti cek ke database)
        if ("admin".equals(username) && "12345".equals(password)) {
            session.setAttribute("isLoggedIn", true);
            return "redirect:/home";
        }

        return "redirect:/login?error"; // jika salah
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
