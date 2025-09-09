package com.employee.repo;



import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import com.employee.model.LeaveBalance;
import com.employee.model.User;


public interface LeaveBalanceRepository extends JpaRepository<LeaveBalance, Long> {
Optional<LeaveBalance> findByEmployee(User employee);

}