package com.chiranjivi.BasicCRUD.repository;

import com.chiranjivi.BasicCRUD.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository {
    public void insert(Employee employee) ;
    public Employee getById(int id) ;
    public List<Employee> getAll();
    public void update(Employee employee) ;
    public void deleteById(int id) ;
}
