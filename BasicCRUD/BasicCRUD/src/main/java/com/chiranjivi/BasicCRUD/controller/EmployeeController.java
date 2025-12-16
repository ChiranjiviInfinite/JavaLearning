package com.chiranjivi.BasicCRUD.controller;

import com.chiranjivi.BasicCRUD.model.Employee;
import com.chiranjivi.BasicCRUD.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // CREATE employee
    @PostMapping
    public String addEmployee(@RequestBody Employee employee) {
        employeeService.insertEmployee(employee);
        return "Employee inserted successfully";
    }

    // GET employee by ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        return employeeService.getEmployeeById(id);
    }

    // GET all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // UPDATE employee
    @PutMapping
    public String updateEmployee(@RequestBody Employee employee) {
        employeeService.updateEmployee(employee);
        return "Employee updated successfully";
    }

    // DELETE employee by id
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        employeeService.deleteEmployeeById(id);
        return "Employee deleted successfully";
    }
}
