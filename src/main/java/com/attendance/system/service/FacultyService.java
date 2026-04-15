package com.attendance.system.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.attendance.system.model.Faculty;
import com.attendance.system.model.Role;
import com.attendance.system.repository.FacultyRepository;

@Service
public class FacultyService {

    private final FacultyRepository facultyRepository;
    private final PasswordEncoder passwordEncoder;

    public FacultyService(FacultyRepository facultyRepository, PasswordEncoder passwordEncoder) {
        this.facultyRepository = facultyRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Faculty> getAll() {
        return facultyRepository.findAll();
    }

    public void save(Faculty faculty) {
        faculty.setRole(Role.FACULTY);
        faculty.setPassword(passwordEncoder.encode(faculty.getPassword()));
        facultyRepository.save(faculty);
    }
}