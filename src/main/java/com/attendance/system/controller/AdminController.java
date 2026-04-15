package com.attendance.system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.attendance.system.facade.AdminManagementFacade;
import com.attendance.system.model.Faculty;

@Controller
public class AdminController {

    private final AdminManagementFacade adminManagementFacade;

    public AdminController(AdminManagementFacade adminManagementFacade) {
        this.adminManagementFacade = adminManagementFacade;
    }

    @GetMapping("/admin/faculty")
    public String facultyManagement(Model model) {
        model.addAttribute("facultyMembers", adminManagementFacade.getAllFaculty());
        model.addAttribute("facultyForm", new Faculty());
        return "admin-faculty";
    }

    @PostMapping("/admin/faculty/add")
    public String addFaculty(Faculty faculty) {
        adminManagementFacade.addFaculty(faculty);
        return "redirect:/admin/faculty";
    }

    @GetMapping("/admin/reports")
    public String reports(Model model) {
        model.addAttribute("attendanceSummaries", adminManagementFacade.buildAttendanceReport());
        return "admin-reports";
    }
}