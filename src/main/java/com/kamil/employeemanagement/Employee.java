package com.kamil.employeemanagement;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String firstName;
    private String lastName;
    private String position;
    private double salary;
    private boolean onLeave;

    @ManyToOne
    @JoinColumn(name = "department_id")
    @JsonIgnoreProperties("employees")
    private Department department;

    public Employee() {
    }


    public Employee(String firstName, String lastName, String position, double salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.salary = salary;
        this.onLeave = false;
    }
    @NotBlank(message = "First name is required")
    public String getFirstName() {
        return firstName;
    }
    @NotBlank(message = "Last name is required")
    public String getLastName() {
        return lastName;
    }
    @NotBlank(message = "Position is required")
    public String getPosition() {
        return position;
    }
    @Positive(message = "Salary must be positive")
    public double getSalary() {
        return salary;
    }

    public int getId() {
        return id;
    }

    public boolean isOnLeave() {
        return onLeave;
    }

    public void setOnLeave(boolean onLeave) {
        this.onLeave = onLeave;
    }

    public Department getDepartment() {
        return  department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}