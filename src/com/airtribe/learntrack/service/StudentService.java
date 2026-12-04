package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Person;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;

import java.util.ArrayList;

public class StudentService {
    private final ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        if (student == null) {
            throw new InvalidInputException("Student cannot be null.");
        }
        if (student.getId() <= 0) {
            throw new InvalidInputException("Student ID must be positive.");
        }
        if (containsStudentId(student.getId())) {
            throw new InvalidInputException("A student with ID " + student.getId() + " already exists.");
        }
        students.add(student);
    }

    public void addStudent(int id, String firstName, String lastName, String email, String batch) {
        if (firstName == null || firstName.trim().isEmpty()
                || lastName == null || lastName.trim().isEmpty()) {
            throw new InvalidInputException("Student name cannot be empty.");
        }
        addStudent(new Student(id, firstName, lastName, email, batch, true));
    }

    public void removeStudent(Student student) {
        if (student == null || !students.remove(student)) {
            throw new EntityNotFoundException("Student not found.");
        }
    }

    public void updateStudent(Student student) {
        if (student == null) {
            throw new InvalidInputException("Student cannot be null.");
        }
        students.set(findStudentIndexById(student.getId()), student);
    }

    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student with ID " + id + " was not found.");
    }

    public void deactivateStudent(int id) {
        findStudentById(id).setActive(false);
    }

    public void listStudents() {
        listStudents(false);
    }

    public void listStudents(boolean activeOnly) {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        boolean found = false;
        for (Student student : students) {
            if (!activeOnly || student.isActive()) {
                Person person = student;
                person.getDisplayName();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No active students found.");
        }
    }

    private boolean containsStudentId(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return true;
            }
        }
        return false;
    }

    private int findStudentIndexById(int id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                return i;
            }
        }
        throw new EntityNotFoundException("Student with ID " + id + " was not found.");
    }
}
