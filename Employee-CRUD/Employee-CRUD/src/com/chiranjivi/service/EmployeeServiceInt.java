package com.chiranjivi.service;

import com.chiranjivi.model.Employee;

import java.util.List;

public interface EmployeeServiceInt {
    public void insertEmployee(Employee employee);
    public Employee getEmployeeById(int id);
    public List<Employee> getAllEmployees();
    public void updateEmployee(Employee employee);
    public void deleteEmployeeById(int id);
}
