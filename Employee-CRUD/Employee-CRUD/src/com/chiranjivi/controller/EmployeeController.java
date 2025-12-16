package com.chiranjivi.controller;

import com.chiranjivi.exception.DuplicateEmployeeException;
import com.chiranjivi.exception.EmployeeNotFoundException;
import com.chiranjivi.exception.InvalidEmployeeIdException;
import com.chiranjivi.exception.InvalidSalaryException;
import com.chiranjivi.model.Employee;
import com.chiranjivi.service.EmployeeService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EmployeeController {

    private EmployeeService employeeService = new EmployeeService("h2");

    private Scanner sc = new Scanner(System.in);

    public void menu(){
        while(true){
            System.out.println("\n--- Employee Management ----");
            System.out.println("1. Add Employee");
            System.out.println("2. View all Employees");
            System.out.println("3. Get employee by Id");
            System.out.println("4. Update employee");
            System.out.println("5. Delete employee by ID");
            System.out.println("6. Exit");

            System.out.println("Enter your choice");

            int choice = 0;

            try{
                choice = sc.nextInt();
            }
            catch (InputMismatchException ex){
                System.out.println("Invalid input! Please input the number");
                sc.nextLine(); // clears the invalid input
                continue;
            }
            switch (choice){
                case 1:
                    addEmployee();
                    break;
                case 2:
                    System.out.println(employeeService.getAllEmployees());
                    break;
                case 3:
                    getEmployeeById();
                    break;
                case 4:
                    updateEmployee();
                    break;
                case 5:
                    deleteEmployee();
                    break;
                case 6:
                    System.out.println("Exiting.....");
                    return;
                default:
                    System.out.println("Invalid choice! Try again");
            }

        }
    }

    private void addEmployee(){
        try{
            System.out.print("Enter Employee ID:");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Employee Name: ");
            String name = sc.nextLine();
            System.out.println("Enter employee salary");
            double salary = sc.nextDouble();
            sc.nextLine();
            System.out.println("Enter employee's department");
            String department = sc.nextLine();

            Employee emp = new Employee(id, name, salary,department);
            employeeService.insertEmployee(emp);
        }
        catch (InputMismatchException e){
            System.out.println("Invalid input type! Please enter correct data.");
            sc.nextLine(); // clear the invalid input.
        }
        catch(InvalidEmployeeIdException | InvalidSalaryException | DuplicateEmployeeException e){
            System.out.println("Error: "+ e.getMessage());
        }

    }

    private void getEmployeeById(){
        try{
            System.out.println("Enter the ID of employee: ");
            int id = sc.nextInt();
            Employee emp = employeeService.getEmployeeById(id);
            System.out.println(emp);
        }catch(InputMismatchException ex){
            System.out.println("Invalid input. Please enter a number for ID");
            sc.nextLine();
        }
        catch(EmployeeNotFoundException ex){
            System.out.println("Error: "+ ex.getMessage());
        }

    }


    private void updateEmployee() {

        try {
            System.out.print("Enter Employee ID:");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Employee Name: ");
            String name = sc.nextLine();
            System.out.println("Enter employee salary");
            double salary = sc.nextDouble();
            sc.nextLine();
            System.out.println("Enter employee's department");
            String department = sc.nextLine();

            Employee emp = new Employee(id, name, salary, department);
            employeeService.updateEmployee(emp);
        }
        catch(InputMismatchException ex){
            System.out.println("Invalid input. Please enter correct data");
            sc.nextLine();
        }
        catch(InvalidEmployeeIdException | InvalidSalaryException | EmployeeNotFoundException ex){
            System.out.println("Error: "+ex.getMessage());
        }
    }
    private void deleteEmployee(){

        try{
            System.out.println("Enter the ID of employee to delete");
            int id = sc.nextInt();

            employeeService.deleteEmployeeById(id);
        }
        catch (InputMismatchException ex){
            System.out.println("Invalid input. Please enter a number.");
            sc.nextLine();
        }
        catch(EmployeeNotFoundException ex){
            System.out.println("Error: "+ex.getMessage());
        }
    }
}
