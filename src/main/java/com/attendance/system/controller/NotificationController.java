package com.attendance.system.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.attendance.system.model.Student;
import com.attendance.system.model.User;
import com.attendance.system.repository.UserRepository;
import com.attendance.system.service.NotificationService;

@Controller
public class NotificationController {

    private final NotificationService notificationService;
    private final UserRepository userRepository;

    public NotificationController(NotificationService notificationService, UserRepository userRepository) {
        this.notificationService = notificationService;
        this.userRepository = userRepository;
    }

    @GetMapping("/student/notifications")
    public String viewNotifications(Model model, Authentication authentication) {
        Student student = getCurrentStudent(authentication);
        model.addAttribute("notifications", notificationService.getNotificationsForStudent(student.getId()));
        return "student-notifications";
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