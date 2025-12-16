package com.chiranjivi.BasicCRUD.repository;

import com.chiranjivi.BasicCRUD.exception.EmployeeNotFoundException;
import com.chiranjivi.BasicCRUD.model.Employee;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Primary
public class EmployeeRepositoryImpl implements EmployeeRepository{


    private final JdbcTemplate jdbcTemplate;
    public EmployeeRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private RowMapper<Employee> employeeRowMapper = (rs, rowNum) ->
            new Employee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("salary"),
                    rs.getString("department")
            );

    @Override
    public void insert(Employee employee) {
        String sql = "INSERT INTO employees (id, name, salary, department) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                employee.getId(),
                employee.getName(),
                employee.getSalary(),
                employee.getDepartment());
    }

    @Override
    public Employee getById(int id) {
        String sql = "SELECT * FROM employees WHERE id = ?";

        List<Employee> employees = jdbcTemplate.query(sql, employeeRowMapper, id);

        if (employees.isEmpty()) {
            throw new EmployeeNotFoundException("Employee with ID " + id + " not found");
        }

        return employees.get(0);
    }

    @Override
    public List<Employee> getAll() {
        String sql = "SELECT * FROM employees";
        return jdbcTemplate.query(sql, employeeRowMapper);
    }

    @Override
    public void update(Employee employee) {
        String sql = "UPDATE employees SET name=?, salary=?, department=? WHERE id=?";
        int rows = jdbcTemplate.update(sql,
                employee.getName(),
                employee.getSalary(),
                employee.getDepartment(),
                employee.getId());

        if (rows == 0) {
            throw new EmployeeNotFoundException("Employee with ID " + employee.getId() + " not found");
        }
    }

    @Override
    public void deleteById(int id) {
        String sql = "DELETE FROM employees WHERE id=?";
        int rows = jdbcTemplate.update(sql, id);

        if (rows == 0) {
            throw new EmployeeNotFoundException("Employee with ID " + id + " not found");
        }
    }
}
