package com.attendance.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.attendance.system.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}