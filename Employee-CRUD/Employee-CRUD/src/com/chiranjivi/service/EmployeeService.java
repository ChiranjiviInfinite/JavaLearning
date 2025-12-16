package com.chiranjivi.service;

import com.chiranjivi.dao.EmployeeDAO;
import com.chiranjivi.daoimpl.EmployeeDAOImpl;
import com.chiranjivi.daoimpl.EmployeeDaoH2Impl;
import com.chiranjivi.exception.DuplicateEmployeeException;
import com.chiranjivi.exception.EmployeeNotFoundException;
import com.chiranjivi.exception.InvalidEmployeeIdException;
import com.chiranjivi.exception.InvalidSalaryException;
import com.chiranjivi.model.Employee;

import java.util.List;

public class EmployeeService implements EmployeeServiceInt{

    //This reference to interface
    private EmployeeDAO employeeDAO;

    public EmployeeService(){}

    //Constructor based approach to decide implementation
    public EmployeeService(String dataSourceType){
        if(dataSourceType.equalsIgnoreCase("list")){
            employeeDAO = new EmployeeDAOImpl();
            System.out.println("Using List based DAO implementation");
        }
        else if(dataSourceType.equalsIgnoreCase("h2")){
            employeeDAO = new EmployeeDaoH2Impl();
            System.out.println("Using H2 Database DAO implementation");
        }
        else{
            throw new IllegalArgumentException("Invalid data source type");
        }
    }
    @Override
    public void insertEmployee(Employee employee) {

        if(employee.getId() <=0){
            throw new InvalidEmployeeIdException("Employee ID must be greater than zero!");
        }

        if(employee.getSalary() <=0){
            throw new InvalidSalaryException("Employee salary must be greater than zero!");
        }

        try{
            Employee existing = employeeDAO.getById(employee.getId());
            throw new DuplicateEmployeeException("Employee already Exists.");
        }
        catch (EmployeeNotFoundException ex){
            employeeDAO.insert(employee);
        }
    }

    @Override
    public Employee getEmployeeById(int id) {
        return employeeDAO.getById(id);
    }

    @Override
    public List<Employee> getAllEmployees(){
        return employeeDAO.getAll();
    }

    @Override
    public void updateEmployee(Employee employee) {

        if(employee.getId()<= 0){
            throw new InvalidEmployeeIdException("Employee ID must be greater than zero!");
        }
        if(employee.getSalary()<=0){
            throw new InvalidSalaryException("Employee salary must be greater then zero!");
        }
        employeeDAO.update(employee);
    }

    @Override
    public void deleteEmployeeById(int id) {
        employeeDAO.deleteById(id);
    }

}
