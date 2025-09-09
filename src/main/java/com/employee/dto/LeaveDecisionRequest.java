package com.employee.dto;

import com.employee.model.LeaveStatus;
import jakarta.validation.constraints.NotNull;

public class LeaveDecisionRequest {
    @NotNull private LeaveStatus status; // APPROVED or REJECTED
    private String managerComment;

    // === Getters & Setters ===
    public LeaveStatus getStatus() { return status; }
    public void setStatus(LeaveStatus status) { this.status = status; }

    public String getManagerComment() { return managerComment; }
    public void setManagerComment(String managerComment) { this.managerComment = managerComment; }
}
