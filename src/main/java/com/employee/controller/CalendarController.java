package com.employee.controller;

import java.security.Principal;
import java.util.List;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.employee.dto.ApiResponse;
import com.employee.model.LeaveRequest;
import com.employee.model.User;
import com.employee.service.LeaveService;


@RestController
@RequestMapping("/api/calendar")
public class CalendarController {
private final LeaveService leaveService;
public CalendarController(LeaveService ls){ this.leaveService = ls; }


@GetMapping("/approved")
public ResponseEntity<ApiResponse<List<LeaveRequest>>> approved(Principal principal){
    // Get the logged-in user
    User u = leaveService.getUserByUsername(principal.getName());
    // Fetch approved leaves for this user
    List<LeaveRequest> approvedLeaves = leaveService.approvedForCalendar(u);
    return ResponseEntity.ok(new ApiResponse<>(true, "OK", approvedLeaves));
}

}