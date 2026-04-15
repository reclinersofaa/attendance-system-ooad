package com.attendance.system.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.attendance.system.model.Attendance;
import com.attendance.system.model.Student;
import com.attendance.system.repository.AttendanceRepository;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    public void recordAttendance(Student student, String subject, LocalDate date, boolean present) {
        Attendance attendance = new Attendance();
        attendance.setStudent(student);
        attendance.setSubject(subject);
        attendance.setDate(date);
        attendance.setPresent(present);
        attendanceRepository.save(attendance);
    }

    public List<Attendance> getHistoryForStudent(Long studentId) {
        return attendanceRepository.findByStudentIdOrderByDateDesc(studentId);
    }

    public long getTotalMarked(Long studentId) {
        return attendanceRepository.countByStudentId(studentId);
    }

    public long getPresentCount(Long studentId) {
        return attendanceRepository.countByStudentIdAndPresentTrue(studentId);
    }

    public double getAttendancePercentage(Long studentId) {
        long total = getTotalMarked(studentId);
        if (total == 0) {
            return 0.0;
        }
        return (getPresentCount(studentId) * 100.0) / total;
    }
}