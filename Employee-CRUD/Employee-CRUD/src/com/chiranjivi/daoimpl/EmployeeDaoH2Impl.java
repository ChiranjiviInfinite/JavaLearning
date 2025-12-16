package com.chiranjivi.daoimpl;

import com.chiranjivi.dao.EmployeeDAO;
import com.chiranjivi.datasource.JdbcTemplate;
import com.chiranjivi.datasource.RowMapper;
import com.chiranjivi.exception.EmployeeNotFoundException;
import com.chiranjivi.model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDaoH2Impl implements EmployeeDAO {

    // OLD CODE
    // private static final String JDBC_URL = "jdbc:h2:~/test";
    // private static final String USER = "sa";
    // private static final String PASSWORD = "";

    // NEW CODE (using JdbcTemplate)
    private final JdbcTemplate jdbcTemplate = new JdbcTemplate();

    // RowMapper for Employee
    private final RowMapper<Employee> employeeMapper = rs -> new Employee(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getDouble("salary"),
            rs.getString("department")
    );

    public EmployeeDaoH2Impl() {
        // OLD CODE
        /*
        createTableIfNotExists();
        */
        // NEW CODE
        String sql = "CREATE TABLE IF NOT EXISTS employee (" +
                "id INT PRIMARY KEY, " +
                "name VARCHAR(100), " +
                "salary DOUBLE, " +
                "department VARCHAR(100))";
        jdbcTemplate.update(sql);
    }

    // OLD CODE
    /*
    private void createTableIfNotExists(){
        String sql = "CREATE TABLE IF NOT EXISTS employee ("
                    + "id INT PRIMARY KEY, "
                    + "name VARCHAR(100), "
                    + "salary DOUBLE, "
                    + "department VARCHAR(100))";

        try(Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
        Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException ex){
            ex.printStackTrace();
        }
    }
    */
    // NEW CODE — no longer needed, table creation handled directly in constructor


    @Override
    public void insert(Employee employee)  {

        // OLD CODE
        /*
        String insertSql = "INSERT INTO employee (id, name, salary, department) VALUES (?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
             PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {

            insertStmt.setInt(1, employee.getId());
            insertStmt.setString(2, employee.getName());
            insertStmt.setDouble(3, employee.getSalary());
            insertStmt.setString(4, employee.getDepartment());
            insertStmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        */

        // NEW CODE (using JdbcTemplate)
        String sql = "INSERT INTO employee (id, name, salary, department) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                employee.getId(),
                employee.getName(),
                employee.getSalary(),
                employee.getDepartment());
    }

    @Override
    public Employee getById(int id) {

        // OLD CODE
        /*
        String sql = "SELECT * FROM employee WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("salary"),
                        rs.getString("department"));
            } else {
                throw new EmployeeNotFoundException("Employee with ID " + id + " not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new EmployeeNotFoundException("Error fetching employee with ID " + id);
        }
        */

        // NEW CODE (using JdbcTemplate)
        Employee emp = jdbcTemplate.queryForObject(
                "SELECT * FROM employee WHERE id = ?", employeeMapper, id);
        if (emp == null) {
            throw new EmployeeNotFoundException("Employee with ID " + id + " not found.");
        }
        return emp;
    }

    @Override
    public List<Employee> getAll() {

        // OLD CODE
        /*
        String sql = "SELECT * FROM employee";
        List<Employee> employees = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                employees.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("salary"),
                        rs.getString("department")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return employees;
        */

        // NEW CODE (using JdbcTemplate)
        return jdbcTemplate.query("SELECT * FROM employee", employeeMapper);
    }

    @Override
    public void update(Employee employee) {

        // OLD CODE
        /*
        String checkSql = "SELECT id FROM employee WHERE id = ?";
        String updateSql = "UPDATE employee SET name = ?, salary = ?, department = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
             PreparedStatement checkStmt = conn.prepareStatement(checkSql);
             PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {

            checkStmt.setInt(1, employee.getId());
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                throw new EmployeeNotFoundException("Employee with ID " + employee.getId() + " not found.");
            }

            updateStmt.setString(1, employee.getName());
            updateStmt.setDouble(2, employee.getSalary());
            updateStmt.setString(3, employee.getDepartment());
            updateStmt.setInt(4, employee.getId());
            updateStmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        */

        // NEW CODE (using JdbcTemplate)
        int rows = jdbcTemplate.update(
                "UPDATE employee SET name=?, salary=?, department=? WHERE id=?",
                employee.getName(),
                employee.getSalary(),
                employee.getDepartment(),
                employee.getId());
        if (rows == 0) {
            throw new EmployeeNotFoundException("Employee with ID " + employee.getId() + " not found.");
        }
    }

    @Override
    public void deleteById(int id)  {

        // OLD CODE
        /*
        String checkSql = "SELECT id FROM employee WHERE id = ?";
        String deleteSql = "DELETE FROM employee WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
             PreparedStatement checkStmt = conn.prepareStatement(checkSql);
             PreparedStatement deleteStmt = conn.prepareStatement(deleteSql)) {

            checkStmt.setInt(1, id);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                throw new EmployeeNotFoundException("Employee with ID " + id + " not found.");
            }

            deleteStmt.setInt(1, id);
            deleteStmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        */

        // NEW CODE (using JdbcTemplate)
        int rows = jdbcTemplate.update("DELETE FROM employee WHERE id=?", id);
        if (rows == 0) {
            throw new EmployeeNotFoundException("Employee with ID " + id + " not found.");
        }
    }
}
