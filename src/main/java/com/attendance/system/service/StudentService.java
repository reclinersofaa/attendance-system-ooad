package com.attendance.system.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.attendance.system.model.Role;
import com.attendance.system.model.Student;
import com.attendance.system.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repo;
    private final PasswordEncoder passwordEncoder;

    public StudentService(StudentRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public void save(Student s) {
        s.setRole(Role.STUDENT);
        s.setPassword(passwordEncoder.encode(s.getPassword()));
        repo.save(s);
    }
}