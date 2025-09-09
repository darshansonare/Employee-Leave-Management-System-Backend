package com.employee.service;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import com.employee.dto.LeaveCreateRequest;
import com.employee.dto.LeaveDecisionRequest;
import com.employee.model.LeaveBalance;
import com.employee.model.LeaveRequest;
import com.employee.model.LeaveStatus;
import com.employee.model.LeaveType;
import com.employee.model.Role;
import com.employee.model.User;
import com.employee.repo.LeaveBalanceRepository;
import com.employee.repo.LeaveRequestRepository;


@Service
public class LeaveService {
private final LeaveRequestRepository leaves;
private final LeaveBalanceRepository balances;
@Autowired
private LeaveBalanceRepository leaveBalanceRepository;
@Autowired
private UserService userService; 

public LeaveService(LeaveRequestRepository leaves, LeaveBalanceRepository balances) {
this.leaves = leaves; this.balances = balances;
}


public List<LeaveRequest> myRequests(User employee){
return leaves.findByEmployee(employee);
}


public LeaveBalance myBalance(User employee) {
    return leaveBalanceRepository.findByEmployee(employee)
        .orElseGet(() -> {
            // Optional: create default balance if not exists
            LeaveBalance lb = new LeaveBalance();
            lb.setEmployee(employee);
            lb.setVacationDays(10); // default
            lb.setSickDays(10);     // default
            return leaveBalanceRepository.save(lb);
        });
}


@Transactional
public LeaveRequest createLeave(User employee, LeaveCreateRequest req){
if (req.getEndDate().isBefore(req.getStartDate())) {
throw new IllegalArgumentException("End date cannot be before start date");
}
LeaveRequest lr = new LeaveRequest();
lr.setEmployee(employee);
lr.setType(req.getType());
lr.setStartDate(req.getStartDate());
lr.setEndDate(req.getEndDate());
lr.setReason(req.getReason());
lr.setStatus(LeaveStatus.PENDING);
return leaves.save(lr);
}


public List<LeaveRequest> pendingForManagers(){
return leaves.findByStatus(LeaveStatus.PENDING);
}


@Transactional
public LeaveRequest decide(Long id, LeaveDecisionRequest req){
    LeaveRequest lr = leaves.findById(id).orElseThrow();

    if (req.getStatus() == LeaveStatus.APPROVED) {
        applyBalanceDeduction(lr); // may throw exception
    }

    lr.setStatus(req.getStatus());
    lr.setManagerComment(req.getManagerComment());
    return lr;
}
private void applyBalanceDeduction(LeaveRequest lr) {
    long days = ChronoUnit.DAYS.between(lr.getStartDate(), lr.getEndDate()) + 1;

    // Get or create LeaveBalance
    LeaveBalance lb = balances.findByEmployee(lr.getEmployee())
        .orElseGet(() -> {
            LeaveBalance newLb = new LeaveBalance();
            newLb.setEmployee(lr.getEmployee());
            newLb.setVacationDays(10); // default
            newLb.setSickDays(10);     // default
            return balances.save(newLb);
        });

    if (lr.getType() == LeaveType.VACATION) {
        if (lb.getVacationDays() < days) throw new IllegalStateException("Insufficient vacation balance");
        lb.setVacationDays(lb.getVacationDays() - (int) days);
    } else if (lr.getType() == LeaveType.SICK) {
        if (lb.getSickDays() < days) throw new IllegalStateException("Insufficient sick balance");
        lb.setSickDays(lb.getSickDays() - (int) days);
    }
    balances.save(lb);
}


public List<LeaveRequest> approvedForCalendar(User employee){
    return leaves.findByEmployeeAndStatus(employee, LeaveStatus.APPROVED);
}


public User getUserByUsername(String username){
    return userService.getByUsername(username);
}
}