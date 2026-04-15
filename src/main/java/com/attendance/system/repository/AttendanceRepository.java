package com.attendance.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.attendance.system.model.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

	List<Attendance> findByStudentIdOrderByDateDesc(Long studentId);

	long countByStudentIdAndPresentTrue(Long studentId);

	long countByStudentId(Long studentId);
}