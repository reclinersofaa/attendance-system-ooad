package com.attendance.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.attendance.system.model.LeaveRequest;

public interface LeaveRepository extends JpaRepository<LeaveRequest, Long> {

	List<LeaveRequest> findByStudentId(Long studentId);
}