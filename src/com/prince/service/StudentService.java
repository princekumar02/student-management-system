package com.prince.service;

import java.sql.SQLException;
import java.util.List;

import com.prince.dao.StudentDAO;
import com.prince.model.Student;

import java.util.List;
import com.prince.model.Student;

public class StudentService {

    private StudentDAO studentDAO = new StudentDAO();

    public void addStudent(String name, int age, String course) throws SQLException {

        // Business validation
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive");
        }

        if (course == null || course.isEmpty()) {
            throw new IllegalArgumentException("Course cannot be empty");
        }

        Student student = new Student(name, age, course);
        studentDAO.addStudent(student);
    }

    public List<Student> getAllStudents() throws SQLException {
    return studentDAO.getAllStudents();
}
public void updateStudent(int id, String name, int age, String course) throws SQLException {

    if (id <= 0) {
        throw new IllegalArgumentException("Invalid student ID");
    }

    if (name == null || name.isEmpty()) {
        throw new IllegalArgumentException("Name cannot be empty");
    }

    if (age <= 0) {
        throw new IllegalArgumentException("Age must be positive");
    }

    if (course == null || course.isEmpty()) {
        throw new IllegalArgumentException("Course cannot be empty");
    }

    studentDAO.updateStudent(id, name, age, course);
}

public void deleteStudent(int id) throws SQLException {

    if (id <= 0) {
        throw new IllegalArgumentException("Invalid student ID");
    }

    studentDAO.deleteStudent(id);
}

public Student getStudentById(int id) throws SQLException {

    if (id <= 0) {
        throw new IllegalArgumentException("Invalid student ID");
    }

    return studentDAO.getStudentById(id);
}
}