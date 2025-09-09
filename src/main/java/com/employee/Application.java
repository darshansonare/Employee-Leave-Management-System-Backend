package com.employee;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;


import com.employee.model.Role;
import com.employee.model.User;
import com.employee.repo.UserRepository;


@SpringBootApplication
public class Application {
public static void main(String[] args) {
SpringApplication.run(Application.class, args);
}


// Seed one manager if not exists
@Bean
CommandLineRunner seed(UserRepository users, PasswordEncoder encoder) {
return args -> {
users.findByUsername("manager").orElseGet(() -> {
User m = new User();
m.setUsername("manager");
m.setPassword(encoder.encode("manager123"));
m.setFullName("Default Manager");
m.setRole(Role.MANAGER);
return users.save(m);
});
};
}
}