package com.employee.controller;



import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


import com.employee.dto.ApiResponse;
import com.employee.dto.AuthResponse;
import com.employee.dto.RegisterRequest;
import com.employee.service.UserService;


record LoginBody(String username, String password) {}

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/auth")
@Validated
public class AuthController {
private final UserService userService;
public AuthController(UserService userService){ this.userService = userService; }


@PostMapping("/register")
public ResponseEntity<ApiResponse<AuthResponse>> register(@RequestBody @Validated RegisterRequest req){
AuthResponse res = userService.register(req);
return ResponseEntity.ok(new ApiResponse<>(true, "Registered", res));
}


@PostMapping("/login")
public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody LoginBody body){
AuthResponse res = userService.login(body.username(), body.password());
return ResponseEntity.ok(new ApiResponse<>(true, "Logged in", res));
}
}