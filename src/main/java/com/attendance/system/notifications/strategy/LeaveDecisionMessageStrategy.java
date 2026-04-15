package com.attendance.system.notifications.strategy;

import com.attendance.system.model.LeaveRequest;

public interface LeaveDecisionMessageStrategy {

    boolean supports(String status);

    String buildMessage(LeaveRequest leaveRequest);
}