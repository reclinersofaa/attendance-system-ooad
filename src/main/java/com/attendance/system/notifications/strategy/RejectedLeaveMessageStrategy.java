package com.attendance.system.notifications.strategy;

import org.springframework.stereotype.Component;

import com.attendance.system.model.LeaveRequest;

@Component
public class RejectedLeaveMessageStrategy implements LeaveDecisionMessageStrategy {

    @Override
    public boolean supports(String status) {
        return "REJECTED".equalsIgnoreCase(status);
    }

    @Override
    public String buildMessage(LeaveRequest leaveRequest) {
        return "Your leave from " + leaveRequest.getStartDate() + " to " + leaveRequest.getEndDate()
                + " was rejected.";
    }
}