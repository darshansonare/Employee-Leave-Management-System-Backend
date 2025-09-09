package com.employee.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.employee.dto.ApiResponse;
import com.employee.dto.LeaveDecisionRequest;
import com.employee.model.LeaveRequest;
import com.employee.model.LeaveStatus;
import com.employee.service.LeaveService;

@RestController
@RequestMapping("/api/manager")
@PreAuthorize("hasRole('MANAGER')")
public class ManagerController {

    private final LeaveService leaveService;

    public ManagerController(LeaveService ls){ 
        this.leaveService = ls; 
    }

    @GetMapping("/pending")
    public ResponseEntity<ApiResponse<List<LeaveRequest>>> pending(){
        return ResponseEntity.ok(new ApiResponse<>(true, "OK", leaveService.pendingForManagers()));
    }

    @PostMapping("/decide/{id}")
    public ResponseEntity<?> decide(@PathVariable Long id, @RequestBody Map<String, String> req) {
        LeaveStatus status = LeaveStatus.valueOf(req.get("status").toUpperCase());
        String comment = req.getOrDefault("managerComment", "");
        LeaveDecisionRequest decisionRequest = new LeaveDecisionRequest();
        decisionRequest.setStatus(status);
        decisionRequest.setManagerComment(comment);
        LeaveRequest updated = leaveService.decide(id, decisionRequest);
        return ResponseEntity.ok(new ApiResponse<>(true, "Updated", updated));
    }

}
