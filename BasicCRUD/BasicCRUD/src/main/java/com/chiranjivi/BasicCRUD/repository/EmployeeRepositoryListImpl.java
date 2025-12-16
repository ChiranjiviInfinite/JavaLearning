package com.chiranjivi.BasicCRUD.repository;

import com.chiranjivi.BasicCRUD.exception.EmployeeNotFoundException;
import com.chiranjivi.BasicCRUD.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepositoryListImpl implements EmployeeRepository{

    private final List<Employee> employees = new ArrayList<>();

    @Override
    public void insert(Employee employee) {

        employees.add(employee);
    }

    @Override
    public Employee getById(int id) {
        return employees.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee with ID " + id + " not found")
                );
    }

    @Override
    public List<Employee> getAll() {
        return employees;
    }

    @Override
    public void update(Employee updatedEmployee) {
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId() == updatedEmployee.getId()) {
                employees.set(i, updatedEmployee);
                return;
            }
        }
        throw new EmployeeNotFoundException("Cannot update — employee not found");
    }

    @Override
    public void deleteById(int id) {
        boolean removed = employees.removeIf(e -> e.getId() == id);

        if (!removed) {
            throw new EmployeeNotFoundException("Cannot delete — employee not found");
        }
    }
}






