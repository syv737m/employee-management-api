package com.kamil.employeemanagement;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
       employees.add(new Employee(1, "Anna", "Nowak", "Java developer",6000));
       employees.add(new Employee(2, "Piotr", "Nowak", "Pythin developer", 5000));
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public Employee findById(int id) {
        for (Employee employee : employees) {
            if (id == employee.getId()) {
                return employee;
            }
        }
        return null;
    }

    public boolean updateEmployee(int id, Employee updateEmployee) {
        Employee existing = findById(id);
        if (existing == null){
            return false;
        }
        employees.remove(existing);
        employees.add(updateEmployee);
        return true;
    }

    public boolean deleteEmployee(int id) {
        Employee existing = findById(id);
        if (existing == null) {
            return false;
        }
        employees.remove(existing);
        return true;
    }
}
