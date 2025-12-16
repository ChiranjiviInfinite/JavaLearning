package com.chiranjivi.BasicCRUD.service;

import com.chiranjivi.BasicCRUD.exception.DuplicateEmployeeException;
import com.chiranjivi.BasicCRUD.exception.EmployeeNotFoundException;
import com.chiranjivi.BasicCRUD.exception.InvalidEmployeeIdException;
import com.chiranjivi.BasicCRUD.exception.InvalidSalaryException;
import com.chiranjivi.BasicCRUD.model.Employee;
import com.chiranjivi.BasicCRUD.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;


    public void insertEmployee(Employee employee) {
        if(employee.getId() <=0){
            throw new InvalidEmployeeIdException("Employee ID must be greater than zero!");
        }
        if(employee.getSalary() <=0){
            throw new InvalidSalaryException("Employee salary must be greater than zero!");
        }

        try {
            employeeRepository.getById(employee.getId());
            throw new DuplicateEmployeeException("Employee already exists.");
        } catch (EmployeeNotFoundException ex) {
            employeeRepository.insert(employee);
        }
    }


    public Employee getEmployeeById(int id) {
        return employeeRepository.getById(id);
    }


    public List<Employee> getAllEmployees() {
        return employeeRepository.getAll();
    }


    public void updateEmployee(Employee employee) {
        if(employee.getId() <= 0){
            throw new InvalidEmployeeIdException("Employee ID must be greater than zero!");
        }

        if(employee.getSalary() <= 0){
            throw new InvalidSalaryException("Employee salary must be greater than zero!");
        }

        employeeRepository.update(employee);
    }


    public void deleteEmployeeById(int id) {
        employeeRepository.deleteById(id);
    }
}
