package com.StudentManagementAPI.demo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final List<Student> studentList = new ArrayList<>();

    public Student addStudent(Student student) {
        studentList.add(student);
        return student;
    }

    public List<Student> getAllStudents() {
        return studentList;
    }

    public Student getStudentById(Long id) {
        return studentList.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public String deleteStudent(Long id) {
        studentList.removeIf(student -> student.getId().equals(id));
        return "Student deleted successfully";
    }
}
