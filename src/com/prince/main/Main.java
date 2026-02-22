package com.prince.main;

import java.util.Scanner;

import com.prince.model.Student;

import com.prince.service.StudentService;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View all Students");
            System.out.println("3. view Student By ID");
            System.out.println("4. Update student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            try {

                switch (choice) {

                    case 1:
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Age: ");
                        int age = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter Course: ");
                        String course = scanner.nextLine();

                        service.addStudent(name, age, course);
                        break;
                    
                     case 2:
                        service.getAllStudents().forEach(student ->                System.out.println(
                        student.getId() + " | " +
                        student.getName() + " | " +
                        student.getAge() + " | " +
                        student.getCourse()
                    )
                );
                break;

                case 3:
    System.out.print("Enter Student ID: ");
    int viewId = scanner.nextInt();
    scanner.nextLine();

    Student student = service.getStudentById(viewId);

    if (student != null) {
        System.out.println(
                student.getId() + " | " +
                student.getName() + " | " +
                student.getAge() + " | " +
                student.getCourse()
        );
    } else {
        System.out.println("Student not found!");
    }
    break;

                case 4:
    System.out.print("Enter Student ID to update: ");
    int id = scanner.nextInt();
    scanner.nextLine();

    System.out.print("Enter New Name: ");
    String newName = scanner.nextLine();

    System.out.print("Enter New Age: ");
    int newAge = scanner.nextInt();
    scanner.nextLine();

    System.out.print("Enter New Course: ");
    String newCourse = scanner.nextLine();

    service.updateStudent(id, newName, newAge, newCourse);
    break;


    case 5:
    System.out.print("Enter Student ID to delete: ");
    int deleteId = scanner.nextInt();
    scanner.nextLine();

    service.deleteStudent(deleteId);
    break;

                   case 6:
                        System.out.println("Exiting...");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");

                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}