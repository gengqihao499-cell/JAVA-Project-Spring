package org.example;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student s){
        students.add(s);
    }

    public List<Student> getAllStudents(){
        return students;
    }
}
