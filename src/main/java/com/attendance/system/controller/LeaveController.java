package com.attendance.system.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.attendance.system.model.LeaveRequest;
import com.attendance.system.model.Student;
import com.attendance.system.model.User;
import com.attendance.system.repository.UserRepository;
import com.attendance.system.service.LeaveService;

@Controller
public class LeaveController {

    private final LeaveService service;
    private final UserRepository userRepository;

    public LeaveController(LeaveService service, UserRepository userRepository) {
        this.service = service;
        this.userRepository = userRepository;
    }

    @GetMapping("/student/leave")
    public String viewStudentLeaves(Model model, Authentication authentication) {
        Student student = getCurrentStudent(authentication);
        model.addAttribute("leaves", service.getAllForStudent(student.getId()));
        return "student-leave";
    }

    @PostMapping("/student/applyLeave")
    public String applyLeave(LeaveRequest leave, Authentication authentication) {
        Student student = getCurrentStudent(authentication);
        service.applyLeave(leave, student);
        return "redirect:/student/leave";
    }

    @GetMapping("/faculty/leaves")
    public String viewLeavesForFaculty(Model model) {
        model.addAttribute("leaves", service.getAllForFacultyReview());
        return "faculty-leave";
    }

    @PostMapping("/faculty/approve/{id}")
    public String approve(@PathVariable Long id) {
        service.approve(id);
        return "redirect:/faculty/leaves";
    }

    @PostMapping("/faculty/reject/{id}")
    public String reject(@PathVariable Long id) {
        service.reject(id);
        return "redirect:/faculty/leaves";
    }

    private Student getCurrentStudent(Authentication authentication) {
        User current = userRepository
            .findByUsername(authentication.getName())
                .orElseThrow(() -> new IllegalArgumentException("Authenticated user not found."));
        if (!(current instanceof Student student)) {
            throw new IllegalArgumentException("Only student users can use this endpoint.");
        }
        return student;
    }
}