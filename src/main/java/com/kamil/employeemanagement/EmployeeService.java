package com.kamil.employeemanagement;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
       employees.add(new Employee("Anna", "Nowak", "Java developer", 6000));
       employees.add(new Employee("Piotr", "Nowak", "Pythin developer", 5000));
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
}
