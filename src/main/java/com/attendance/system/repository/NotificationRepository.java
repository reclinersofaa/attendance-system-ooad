package com.attendance.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.attendance.system.model.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByStudentIdOrderBySentAtDesc(Long studentId);
}