package com.employee.model;

import jakarta.persistence.*;

@Entity
@Table(name = "leave_balances")
public class LeaveBalance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int vacationDays = 10; // default
    private int sickDays = 10;     // default

    @OneToOne
    @JoinColumn(name = "employee_id", nullable = false, unique = true)
    private User employee;

    // === Constructors ===
    public LeaveBalance() {}

    public LeaveBalance(User employee, int vacationDays, int sickDays) {
        this.employee = employee;
        this.vacationDays = vacationDays;
        this.sickDays = sickDays;
    }

    // === Getters & Setters ===
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public int getVacationDays() {
        return vacationDays;
    }
    public void setVacationDays(int vacationDays) {
        this.vacationDays = vacationDays;
    }

    public int getSickDays() {
        return sickDays;
    }
    public void setSickDays(int sickDays) {
        this.sickDays = sickDays;
    }

    public User getEmployee() {
        return employee;
    }
    public void setEmployee(User employee) {
        this.employee = employee;
    }
}
