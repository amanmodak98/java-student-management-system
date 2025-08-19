package com.codec.studentmanagement.controller;

import com.codec.studentmanagement.model.Mark;
import com.codec.studentmanagement.model.Student;
import com.codec.studentmanagement.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/marks")
public class MarkController {
    private final StudentService studentService;

    public MarkController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/student/{studentId}")
    public String list(@PathVariable Long studentId, Model model) {
        Student s = studentService.findStudent(studentId).orElseThrow();
        model.addAttribute("student", s);
        model.addAttribute("marks", studentService.getMarksForStudent(studentId));
        model.addAttribute("newMark", new Mark());
        return "marks/list";
    }

    @PostMapping("/student/{studentId}")
    public String addMark(@PathVariable Long studentId, @ModelAttribute("newMark") Mark mark) {
        studentService.addMark(studentId, mark.getSubject(), mark.getScore());
        return "redirect:/marks/student/" + studentId;
    }

    @PostMapping("/{markId}/delete")
    public String deleteMark(@PathVariable Long markId, @RequestParam Long studentId) {
        studentService.deleteMark(markId);
        return "redirect:/marks/student/" + studentId;
    }
}
