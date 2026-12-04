package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;

import java.util.ArrayList;

public class EnrollmentService {
    private final ArrayList<Enrollment> enrollments = new ArrayList<>();

    public void addEnrollment(Enrollment enrollment) {
        if (enrollment == null) {
            throw new InvalidInputException("Enrollment cannot be null.");
        }
        if (enrollment.getId() <= 0 || enrollment.getStudentId() <= 0 || enrollment.getCourseId() <= 0) {
            throw new InvalidInputException("Enrollment and related entity IDs must be positive.");
        }
        for (Enrollment existingEnrollment : enrollments) {
            if (existingEnrollment.getId() == enrollment.getId()) {
                throw new InvalidInputException("An enrollment with ID " + enrollment.getId() + " already exists.");
            }
        }
        enrollments.add(enrollment);
    }

    public void listEnrollmentsForStudent(int studentId) {
        boolean found = false;
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                System.out.println(enrollment);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No enrollments found for student ID " + studentId + ".");
        }
    }

    public void updateEnrollmentStatus(int enrollmentId, Enrollment.Status status) {
        if (status == null) {
            throw new InvalidInputException("Enrollment status cannot be null.");
        }
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == enrollmentId) {
                enrollment.setStatus(status);
                return;
            }
        }
        throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " was not found.");
    }
}
