package com.attendance.system.events;

import java.util.List;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.attendance.system.model.LeaveRequest;
import com.attendance.system.notifications.strategy.LeaveDecisionMessageStrategy;
import com.attendance.system.service.NotificationService;

@Component
public class LeaveStatusChangedListener {

    private final NotificationService notificationService;
    private final List<LeaveDecisionMessageStrategy> strategies;

    public LeaveStatusChangedListener(NotificationService notificationService,
            List<LeaveDecisionMessageStrategy> strategies) {
        this.notificationService = notificationService;
        this.strategies = strategies;
    }

    @EventListener
    public void onLeaveStatusChanged(LeaveStatusChangedEvent event) {
        LeaveRequest leaveRequest = event.getLeaveRequest();
        String message = strategies.stream()
                .filter(strategy -> strategy.supports(leaveRequest.getStatus()))
                .findFirst()
                .map(strategy -> strategy.buildMessage(leaveRequest))
                .orElse("Your leave status was updated to " + leaveRequest.getStatus() + ".");

        if (leaveRequest.getStudent() != null) {
            notificationService.notifyStudent(leaveRequest.getStudent(), message);
        }
    }
}