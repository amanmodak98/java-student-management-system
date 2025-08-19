package com.codec.studentmanagement.controller;

import com.codec.studentmanagement.model.Student;
import jakarta.validation.Valid;
import com.codec.studentmanagement.service.StudentService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public String list(Model model) {
    model.addAttribute("students", studentService.findAllStudents());
    model.addAttribute("studentService", studentService);
        return "students/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("student", new Student());
        return "students/form";
    }

    @PostMapping
    public String create(@ModelAttribute("student") @Valid Student student, BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) {
            return "students/form";
        }
        studentService.saveStudent(student);
        ra.addFlashAttribute("toastSuccess", "Student created successfully");
        return "redirect:/students";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Student s = studentService.findStudent(id).orElseThrow();
        model.addAttribute("student", s);
        return "students/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("student") @Valid Student student, BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) {
            return "students/form";
        }
        student.setId(id);
        studentService.saveStudent(student);
        ra.addFlashAttribute("toastSuccess", "Student updated successfully");
        return "redirect:/students";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        studentService.deleteStudent(id);
        ra.addFlashAttribute("toastSuccess", "Student deleted");
        return "redirect:/students";
    }

    @GetMapping("/report.csv")
    public ResponseEntity<byte[]> csvReport() {
        String csv = studentService.generateCsvReport();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=report.csv")
                .contentType(MediaType.TEXT_PLAIN)
                .body(csv.getBytes());
    }
}
