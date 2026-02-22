package com.prince.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

import com.prince.model.Student;
import com.prince.util.DBConnection;

public class StudentDAO {

    public void addStudent(Student student) throws SQLException {

        String sql = "INSERT INTO students (name, age, course) VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, student.getName());
            preparedStatement.setInt(2, student.getAge());
            preparedStatement.setString(3, student.getCourse());

            preparedStatement.executeUpdate();

            System.out.println("Student inserted successfully!");

        }
    }


public List<Student> getAllStudents() throws SQLException {

    String sql = "SELECT * FROM students";

    List<Student> students = new ArrayList<>();

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement preparedStatement = connection.prepareStatement(sql);
         ResultSet resultSet = preparedStatement.executeQuery()) {

        while (resultSet.next()) {

            Student student = new Student(
                    resultSet.getInt("id"),
                    resultSet.getString("name"),
                    resultSet.getInt("age"),
                    resultSet.getString("course")
            );

            students.add(student);
        }
    }

    return students;
}

public void updateStudent(int id, String name, int age, String course) throws SQLException {

    String sql = "UPDATE students SET name = ?, age = ?, course = ? WHERE id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

        preparedStatement.setString(1, name);
        preparedStatement.setInt(2, age);
        preparedStatement.setString(3, course);
        preparedStatement.setInt(4, id);

        int rowsUpdated = preparedStatement.executeUpdate();

        if (rowsUpdated > 0) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
}

public void deleteStudent(int id) throws SQLException {

    String sql = "DELETE FROM students WHERE id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

        preparedStatement.setInt(1, id);

        int rowsDeleted = preparedStatement.executeUpdate();

        if (rowsDeleted > 0) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
}

public Student getStudentById(int id) throws SQLException {

    String sql = "SELECT * FROM students WHERE id = ?";
    Student student = null;

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

        preparedStatement.setInt(1, id);

        try (ResultSet resultSet = preparedStatement.executeQuery()) {

            if (resultSet.next()) {
                student = new Student(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getInt("age"),
                        resultSet.getString("course")
                );
            }
        }
    }

    return student;
}
}
