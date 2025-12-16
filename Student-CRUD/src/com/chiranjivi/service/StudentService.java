package com.chiranjivi.service;

import com.chiranjivi.exception.StudentNotFoundException;
import com.chiranjivi.model.Student;
import com.chiranjivi.repository.StudentRepository;

import java.util.List;

public class StudentService {

    private StudentRepository repository = new StudentRepository();

    public void addStudent(Student student){
        repository.add(student);
    }

    public Student getStudentById(int id) throws StudentNotFoundException {
        return repository.getById(id);
    }

    public List<Student> getAllStudents(){
        return repository.getAll();
    }

    public void updateStudent(Student student) throws StudentNotFoundException{
        repository.upadate(student);
    }

    public void deleteStudent(int id) throws StudentNotFoundException{
        repository.delete(id);
    }
}
