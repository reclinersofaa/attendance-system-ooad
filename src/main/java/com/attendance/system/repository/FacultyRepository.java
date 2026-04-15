package com.attendance.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.attendance.system.model.Faculty;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {
}