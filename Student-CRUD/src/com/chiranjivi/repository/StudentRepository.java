package com.chiranjivi.repository;
import com.chiranjivi.exception.StudentNotFoundException;
import com.chiranjivi.model.Student;

import java.util.ArrayList;
import java.util.List;


public class StudentRepository {

    private List<Student> students = new ArrayList<>();

    public void add(Student student){
        students.add(student);
    }

    public Student getById(int id) throws StudentNotFoundException {
        for(Student s : students){
            if(s.getId() == id){
                return s;
            }
        }
        throw new StudentNotFoundException("Student with ID " + id + " not found!");
    }

    public List<Student> getAll(){
        return students;
    }

    public void upadate(Student updatedStudent) throws StudentNotFoundException{
        for(int i=0; i < students.size(); i++){
            if(students.get(i).getId() == updatedStudent.getId()){
                students.set(i, updatedStudent);
                return;
            }
        }
        throw new StudentNotFoundException("Cannot update. Student with ID " + updatedStudent.getId() +" not found!");

    }

    public void delete(int id) throws StudentNotFoundException {
        Student s = getById(id);
        students.remove(s);

    }

}
