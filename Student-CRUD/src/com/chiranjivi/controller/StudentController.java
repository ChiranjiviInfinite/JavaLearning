package com.chiranjivi.controller;

import com.chiranjivi.exception.StudentNotFoundException;
import com.chiranjivi.model.Student;
import com.chiranjivi.service.StudentService;
import com.chiranjivi.view.StudentView;

public class StudentController {

    private StudentService service = new StudentService();
    private StudentView view = new StudentView();

    public void start(){
        while(true){
            int choice = view.showMenu();

            try{
                switch(choice){
                    case 1 -> {
                        Student student = view.getStudentDetails();
                        service.addStudent(student);
                        view.showMessage("Student added Successfully.");
                    }
                    case 2 -> {
                        int id = view.getStudentId();
                        Student student = service.getStudentById(id);
                        view.displayStudent(student);
                    }
                    case 3 -> {
                        view.displayAllStudents(service.getAllStudents());
                    }
                    case 4 -> {
                        Student updated = view.getStudentDetails();
                        service.updateStudent(updated);
                        view.showMessage("Student updated successfully.");
                    }
                    case 5 -> {
                        int id = view.getStudentId();
                        service.deleteStudent(id);
                        view.showMessage("Student deleted successfully.");
                    }
                    case 6 -> {
                        view.showMessage("Exiting");
                        return;
                    }
                    default -> view.showMessage("Invalid choice.");
                }
            }
            catch (StudentNotFoundException e){
                view.showMessage(e.getMessage());
            }
        }
    }
}
