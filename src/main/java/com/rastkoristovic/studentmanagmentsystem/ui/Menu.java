package com.rastkoristovic.studentmanagmentsystem.ui;

import com.rastkoristovic.studentmanagmentsystem.model.Student;
import com.rastkoristovic.studentmanagmentsystem.service.StudentService;

import java.util.Scanner;

public class Menu {

    private StudentService service = new StudentService();
    private Scanner scanner = new Scanner(System.in);

    public void start() {

        int choice;

        do {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Show All Students");
            System.out.println("3. Find Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");

            System.out.print("Choose: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    service.showAllStudents();
                    break;

                case 3:
                    findStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");

            }

        } while (choice != 0);

    }

    private void addStudent() {

        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Course: ");
        String course = scanner.nextLine();

        Student student = new Student(id, name, age, course);

        service.addStudent(student);

        System.out.println("Student added.");
    }

    private void findStudent() {

        System.out.print("Enter ID: ");
        int id = scanner.nextInt();

        Student student = service.findStudentById(id);

        if (student != null)
            System.out.println(student);
        else
            System.out.println("Student not found.");
    }

    private void updateStudent() {

        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("New name: ");
        String name = scanner.nextLine();

        System.out.print("New age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("New course: ");
        String course = scanner.nextLine();

        if (service.updateStudent(id, name, age, course))
            System.out.println("Student updated.");
        else
            System.out.println("Student not found.");
    }

    private void deleteStudent() {

        System.out.print("Enter ID: ");
        int id = scanner.nextInt();

        if (service.deleteStudent(id))
            System.out.println("Student deleted.");
        else
            System.out.println("Student not found.");
    }

}
