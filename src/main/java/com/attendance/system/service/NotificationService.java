package com.attendance.system.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.attendance.system.model.Notification;
import com.attendance.system.model.Student;
import com.attendance.system.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public void notifyStudent(Student student, String message) {
        Notification notification = new Notification();
        notification.setStudent(student);
        notification.setMessage(message);
        notification.setSentAt(LocalDateTime.now());
        notification.setReadFlag(false);
        notificationRepository.save(notification);
    }

    public List<Notification> getNotificationsForStudent(Long studentId) {
        return notificationRepository.findByStudentIdOrderBySentAtDesc(studentId);
    }
}