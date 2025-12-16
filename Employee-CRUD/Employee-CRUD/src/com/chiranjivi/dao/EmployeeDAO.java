package com.chiranjivi.dao;

import com.chiranjivi.exception.DuplicateEmployeeException;
import com.chiranjivi.exception.EmployeeNotFoundException;
import com.chiranjivi.model.Employee;

import java.util.List;

public interface EmployeeDAO {

    public void insert(Employee employee) ;
    public Employee getById(int id) ;
    public List<Employee> getAll();
    public void update(Employee employee) ;
    public void deleteById(int id) ;
}
