package com.employee.dto;

import java.time.LocalDate;
import com.employee.model.LeaveType;
import jakarta.validation.constraints.NotNull;

public class LeaveCreateRequest {
    @NotNull private LeaveType type;
    @NotNull private LocalDate startDate;
    @NotNull private LocalDate endDate;
    private String reason;

    // === Getters & Setters ===
    public LeaveType getType() { return type; }
    public void setType(LeaveType type) { this.type = type; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
