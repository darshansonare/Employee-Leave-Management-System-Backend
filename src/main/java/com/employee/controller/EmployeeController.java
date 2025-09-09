package com.employee.controller;

import java.security.Principal;
import java.util.List;


import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


import com.employee.dto.ApiResponse;
import com.employee.dto.LeaveCreateRequest;
import com.employee.model.LeaveBalance;
import com.employee.model.LeaveRequest;
import com.employee.model.User;
import com.employee.service.LeaveService;
import com.employee.service.UserService;


@RestController
@RequestMapping("/api/employee")
@PreAuthorize("hasRole('EMPLOYEE')")
public class EmployeeController {
private final LeaveService leaveService;
private final UserService userService;
public EmployeeController(LeaveService ls, UserService us){ this.leaveService = ls; this.userService = us; }


@GetMapping("/me/requests")
public ResponseEntity<ApiResponse<List<LeaveRequest>>> myRequests(Principal principal){
User u = userService.getByUsername(principal.getName());
return ResponseEntity.ok(new ApiResponse<>(true, "OK", leaveService.myRequests(u)));
}


@GetMapping("/me/balance")
public ResponseEntity<ApiResponse<LeaveBalance>> myBalance(Principal principal){
User u = userService.getByUsername(principal.getName());
return ResponseEntity.ok(new ApiResponse<>(true, "OK", leaveService.myBalance(u)));
}


@PostMapping("/leave")
public ResponseEntity<ApiResponse<LeaveRequest>> create(@RequestBody @Validated LeaveCreateRequest req, Principal principal){
User u = userService.getByUsername(principal.getName());
LeaveRequest lr = leaveService.createLeave(u, req);
return ResponseEntity.ok(new ApiResponse<>(true, "Created", lr));
}
}