package com.attendance.system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.attendance.system.model.Student;
import com.attendance.system.service.StudentService;

@Controller
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/admin/students")
    public String viewStudents(Model model) {
        model.addAttribute("students", service.getAll());
        return "students";
    }

    @PostMapping("/admin/students/add")
    public String addStudent(Student student) {
        service.save(student);
        return "redirect:/admin/students";
    }
}