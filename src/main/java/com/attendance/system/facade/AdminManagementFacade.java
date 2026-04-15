package com.attendance.system.facade;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.attendance.system.dto.AttendanceSummary;
import com.attendance.system.model.Faculty;
import com.attendance.system.model.Student;
import com.attendance.system.service.AttendanceService;
import com.attendance.system.service.FacultyService;
import com.attendance.system.service.StudentService;

@Component
public class AdminManagementFacade {

    private final FacultyService facultyService;
    private final StudentService studentService;
    private final AttendanceService attendanceService;

    public AdminManagementFacade(FacultyService facultyService, StudentService studentService,
            AttendanceService attendanceService) {
        this.facultyService = facultyService;
        this.studentService = studentService;
        this.attendanceService = attendanceService;
    }

    public List<Faculty> getAllFaculty() {
        return facultyService.getAll();
    }

    public void addFaculty(Faculty faculty) {
        facultyService.save(faculty);
    }

    public List<AttendanceSummary> buildAttendanceReport() {
        List<AttendanceSummary> attendanceSummaries = new ArrayList<>();
        for (Student student : studentService.getAll()) {
            long totalMarked = attendanceService.getTotalMarked(student.getId());
            long presentCount = attendanceService.getPresentCount(student.getId());
            double percentage = attendanceService.getAttendancePercentage(student.getId());
            attendanceSummaries.add(new AttendanceSummary(student, totalMarked, presentCount, percentage));
        }
        return attendanceSummaries;
    }
}