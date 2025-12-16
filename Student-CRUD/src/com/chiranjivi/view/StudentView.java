package com.chiranjivi.view;

import com.chiranjivi.model.Student;

import java.util.List;
import java.util.Scanner;

public class StudentView {

    private Scanner scanner = new Scanner(System.in);
    public int showMenu(){
        System.out.println("\n==== Student Management Menu =====");
        System.out.println("1. Add Student");
        System.out.println("2. Search Student by ID");
        System.out.println("3. View All Students.");
        System.out.println("4. Update Student.");
        System.out.println("5. Delete Student.");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
        return scanner.nextInt();

    }

    public Student getStudentDetails(){
        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age:");
        int age = scanner.nextInt();
        return new Student(id, name, age);
    }

    public int getStudentId(){
        System.out.print("Enter Student ID: ");
        return scanner.nextInt();
    }

    public void displayStudent(Student student){
        System.out.println(student);
    }

    public void displayAllStudents(List<Student> students){
        if(students.isEmpty()){
            System.out.println("No students found.");
        }
        else{
            for(Student s: students){
                System.out.println(s);
            }
        }
    }
    public void showMessage(String message){
        System.out.println(message);
    }

}
