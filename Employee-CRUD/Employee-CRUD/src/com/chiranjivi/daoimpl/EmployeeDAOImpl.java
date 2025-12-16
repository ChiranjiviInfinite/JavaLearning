package com.chiranjivi.daoimpl;

import com.chiranjivi.dao.EmployeeDAO;
import com.chiranjivi.exception.DuplicateEmployeeException;
import com.chiranjivi.exception.EmployeeNotFoundException;
import com.chiranjivi.model.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeDAOImpl implements EmployeeDAO {


    private List<Employee> employees = new ArrayList<>();

    @Override
    public void insert(Employee employee) {
        employees.add(employee);
    }

    @Override
    public Employee getById(int id) {
        for(Employee e : employees){
            if(e.getId() == id){
                return e;
            }
        }
        throw new EmployeeNotFoundException("The entered id employee doesn't exist.");
    }

    @Override
    public List<Employee> getAll() {
        return employees;
    }

    @Override
    public void update(Employee updatedEmployee) {
        for(int i=0; i<employees.size(); i++){
            if(updatedEmployee.getId() == employees.get(i).getId()) {
                employees.set(i, updatedEmployee);
                return;
            }
        }
        throw new EmployeeNotFoundException("The entered employee does not exist to update.");

    }

    @Override
    public void deleteById(int id)  {
        for(int i=0; i<employees.size(); i++){
            if(id == employees.get(i).getId()){
                employees.remove(i);
                return;
            }
        }
        throw new EmployeeNotFoundException("The entered employee id does not exist to delete.");
    }
}
