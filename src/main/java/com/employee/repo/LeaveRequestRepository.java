package com.employee.repo;




import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import com.employee.model.LeaveRequest;
import com.employee.model.LeaveStatus;
import com.employee.model.User;


public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
List<LeaveRequest> findByEmployee(User employee);
List<LeaveRequest> findByStatus(LeaveStatus status);
List<LeaveRequest> findByEmployeeAndStatus(User employee, LeaveStatus status);
List<LeaveRequest> findByStatusAndEmployee_Role(LeaveStatus status, com.employee.model.Role role);
}