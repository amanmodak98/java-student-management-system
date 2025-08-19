package com.codec.studentmanagement.controller;

import com.codec.studentmanagement.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final StudentService studentService;

    public HomeController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalStudents", studentService.countStudents());
        model.addAttribute("averageScore", Math.round(studentService.averageScoreAll()*100.0)/100.0);
        model.addAttribute("recentStudents", studentService.recentStudents(5));
        return "index";
    }
}
