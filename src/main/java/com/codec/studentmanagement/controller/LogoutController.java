package com.codec.studentmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LogoutController {
    @GetMapping("/logout")
    public String logout() {
        // Placeholder: add Spring Security later; for now just redirect
        return "redirect:/";
    }
}
