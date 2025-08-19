package com.codec.studentmanagement.controller;

import com.codec.studentmanagement.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/reports")
public class ReportController {
    private final StudentService studentService;

    public ReportController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public String reportPage(Model model) {
        model.addAttribute("students", studentService.findAllStudents());
        return "reports/index";
    }

    @GetMapping("/performance.json")
    @ResponseBody
    public Object performance() {
        return studentService.performanceByCourse();
    }
}
