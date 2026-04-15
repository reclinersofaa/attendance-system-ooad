package com.attendance.system.service;

import org.springframework.stereotype.Service;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;

import com.attendance.system.events.LeaveStatusChangedEvent;
import com.attendance.system.model.LeaveRequest;
import com.attendance.system.model.Student;
import com.attendance.system.repository.LeaveRepository;

@Service
public class LeaveService {

    private final LeaveRepository repo;
    private final ApplicationEventPublisher eventPublisher;

    public LeaveService(LeaveRepository repo, ApplicationEventPublisher eventPublisher) {
        this.repo = repo;
        this.eventPublisher = eventPublisher;
    }

    public void applyLeave(LeaveRequest leave, Student student) {
        leave.setStatus("PENDING");
        leave.setStudent(student);
        repo.save(leave);
    }

    public List<LeaveRequest> getAllForFacultyReview() {
        return repo.findAll();
    }

    public List<LeaveRequest> getAllForStudent(Long studentId) {
        return repo.findByStudentId(studentId);
    }

    public void approve(Long id) {
        LeaveRequest l = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Leave request not found: " + id));
        l.setStatus("APPROVED");
        repo.save(l);
        eventPublisher.publishEvent(new LeaveStatusChangedEvent(l));
    }

    public void reject(Long id) {
        LeaveRequest l = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Leave request not found: " + id));
        l.setStatus("REJECTED");
        repo.save(l);
        eventPublisher.publishEvent(new LeaveStatusChangedEvent(l));
    }
}