package com.employee.service;




import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.employee.dto.AuthResponse;

import com.employee.dto.RegisterRequest;
import com.employee.model.LeaveBalance;
import com.employee.model.Role;
import com.employee.model.User;
import com.employee.repo.LeaveBalanceRepository;
import com.employee.repo.UserRepository;
import com.employee.security.JwtService;


@Service
public class UserService {
private final UserRepository users;
private final LeaveBalanceRepository balances;
private final PasswordEncoder encoder;
private final AuthenticationManager authManager;
private final JwtService jwtService;


public UserService(UserRepository users, LeaveBalanceRepository balances, PasswordEncoder encoder,
AuthenticationManager authManager, JwtService jwtService) {
this.users = users; this.balances = balances; this.encoder = encoder; this.authManager = authManager; this.jwtService = jwtService;
}


public AuthResponse register(RegisterRequest req) {
    User u = users.findByUsername(req.getUsername())
            .orElse(new User()); // create new if not exist

    u.setUsername(req.getUsername());
    u.setPassword(encoder.encode(req.getPassword()));
    u.setFullName(req.getFullName());
    u.setRole(req.getRole() == null ? Role.EMPLOYEE : req.getRole());

    users.save(u);

    // init leave balance if employee & new user
    if (u.getId() == null && u.getRole() == Role.EMPLOYEE) {
        LeaveBalance lb = new LeaveBalance();
        lb.setEmployee(u);
        balances.save(lb);
    }

    // generate token
    UserDetails details = org.springframework.security.core.userdetails.User
            .withUsername(u.getUsername())
            .password(u.getPassword())
            .roles(u.getRole().name())
            .build();
    String token = jwtService.generateToken(details);

    AuthResponse res = new AuthResponse();
    res.setToken(token);
    res.setUsername(u.getUsername());
    res.setRole(u.getRole().name());
    return res;
}


public AuthResponse login(String username, String password) {
Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
User u = users.findByUsername(username).orElseThrow();
String token = jwtService.generateToken((UserDetails) auth.getPrincipal());
AuthResponse res = new AuthResponse();
res.setToken(token);
res.setUsername(u.getUsername());
res.setRole(u.getRole().name());
return res;
}


public User getByUsername(String username){ return users.findByUsername(username).orElseThrow(); }
}