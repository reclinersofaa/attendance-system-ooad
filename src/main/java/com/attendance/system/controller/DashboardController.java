package com.attendance.system.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {
        for (GrantedAuthority authority : authentication.getAuthorities()) {
            if ("ROLE_ADMIN".equals(authority.getAuthority())) {
                return "redirect:/admin/home";
            }
            if ("ROLE_FACULTY".equals(authority.getAuthority())) {
                return "redirect:/faculty/home";
            }
            if ("ROLE_STUDENT".equals(authority.getAuthority())) {
                return "redirect:/student/home";
            }
        }
        return "redirect:/login";
    }

    @GetMapping("/admin/home")
    public String adminHome() {
        return "admin-home";
    }

    @GetMapping("/faculty/home")
    public String facultyHome() {
        return "faculty-home";
    }

    @GetMapping("/student/home")
    public String studentHome() {
        return "student-home";
    }
}