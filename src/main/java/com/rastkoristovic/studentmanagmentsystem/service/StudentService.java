package com.rastkoristovic.studentmanagmentsystem.service;

import com.rastkoristovic.studentmanagmentsystem.model.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public void showAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    public Student findStudentById(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    public boolean deleteStudent(int id) {

        Student student = findStudentById(id);

        if (student != null) {
            students.remove(student);
            return true;
        }

        return false;
    }

    public boolean updateStudent(int id, String name, int age, String course) {

        Student student = findStudentById(id);

        if (student != null) {

            student.setName(name);
            student.setAge(age);
            student.setCourse(course);

            return true;
        }

        return false;
    }

}