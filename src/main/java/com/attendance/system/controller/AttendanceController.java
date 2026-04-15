package com.attendance.system.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.attendance.system.dto.AttendanceMarkRequest;
import com.attendance.system.model.Student;
import com.attendance.system.model.User;
import com.attendance.system.repository.StudentRepository;
import com.attendance.system.repository.UserRepository;
import com.attendance.system.service.AttendanceService;
import com.attendance.system.service.StudentService;

@Controller
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final StudentService studentService;
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;

    public AttendanceController(AttendanceService attendanceService, StudentService studentService,
            StudentRepository studentRepository, UserRepository userRepository) {
        this.attendanceService = attendanceService;
        this.studentService = studentService;
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/student/attendance")
    public String studentAttendance(Model model, Authentication authentication) {
        Student student = getCurrentStudent(authentication);
        model.addAttribute("history", attendanceService.getHistoryForStudent(student.getId()));
        model.addAttribute("percentage", attendanceService.getAttendancePercentage(student.getId()));
        model.addAttribute("presentCount", attendanceService.getPresentCount(student.getId()));
        model.addAttribute("totalMarked", attendanceService.getTotalMarked(student.getId()));
        return "student-attendance";
    }

    @GetMapping("/faculty/attendance")
    public String facultyAttendance(Model model) {
        model.addAttribute("students", studentService.getAll());
        model.addAttribute("attendanceForm", new AttendanceMarkRequest());
        return "faculty-attendance";
    }

    @PostMapping("/faculty/attendance/mark")
    public String markAttendance(@ModelAttribute("attendanceForm") AttendanceMarkRequest attendanceForm) {
        Student student = studentRepository.findById(attendanceForm.getStudentId())
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + attendanceForm.getStudentId()));
        attendanceService.recordAttendance(student, attendanceForm.getSubject(), attendanceForm.getDate(),
                attendanceForm.isPresent());
        return "redirect:/faculty/attendance?marked";
    }

    private Student getCurrentStudent(Authentication authentication) {
        User current = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new IllegalArgumentException("Authenticated user not found."));
        if (!(current instanceof Student student)) {
            throw new IllegalArgumentException("Only student users can use this endpoint.");
        }
        return student;
    }
}