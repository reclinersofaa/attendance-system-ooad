package com.attendance.system.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.attendance.system.dto.RegisterRequest;
import com.attendance.system.factory.UserFactory;
import com.attendance.system.model.Administrator;
import com.attendance.system.model.Faculty;
import com.attendance.system.model.Role;
import com.attendance.system.model.Student;
import com.attendance.system.model.User;
import com.attendance.system.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(RegisterRequest request) {
        if (request.getRole() == null) {
            throw new IllegalArgumentException("Role is required.");
        }
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username already exists.");
        }

        User user = UserFactory.createUser(request.getRole());
        user.setName(request.getName());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        if (user instanceof Student student) {
            student.setRollNo(request.getRollNo());
            student.setCurrentSem(request.getCurrentSem());
        } else if (user instanceof Faculty faculty) {
            faculty.setEmployeeId(request.getEmployeeId());
            faculty.setDepartment(request.getDepartment());
        } else if (user instanceof Administrator administrator) {
            administrator.setAdminId(request.getAdminId());
        }

        userRepository.save(user);
    }
}