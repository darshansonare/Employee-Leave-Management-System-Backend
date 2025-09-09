package com.employee.dto;



import com.employee.model.Role;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;





@Data
class LoginRequest {
@NotBlank private String username;
@NotBlank private String password;
}


