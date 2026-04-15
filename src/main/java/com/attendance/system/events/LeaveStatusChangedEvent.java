package com.attendance.system.events;

import com.attendance.system.model.LeaveRequest;

public class LeaveStatusChangedEvent {

    private final LeaveRequest leaveRequest;

    public LeaveStatusChangedEvent(LeaveRequest leaveRequest) {
        this.leaveRequest = leaveRequest;
    }

    public LeaveRequest getLeaveRequest() {
        return leaveRequest;
    }
}