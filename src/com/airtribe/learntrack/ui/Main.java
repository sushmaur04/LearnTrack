package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.Scanner;
import java.util.Locale;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();

    public static void main(String[] args) {

        while (true) {
            printMainMenu();
            try {
                int choice = readPositiveInt("Choose an option: ");
                switch (choice) {
                    case 1:
                        manageStudents();
                        break;
                    case 2:
                        manageCourses();
                        break;
                    case 3:
                        manageEnrollments();
                        break;
                    case 4:
                        System.out.println("Thank you for using LearnTrack.");
                        return;
                    default:
                        System.out.println("Invalid menu option.Please choose a valid option.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n===== LearnTrack =====");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
    }

    private static void manageStudents() {
        System.out.println("\n--- Student Management ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Deactivate Student");
        System.out.println("5. Back");

        int choice = readPositiveInt("Choose an option: ");
        switch (choice) {
            case 1:
                addStudent();
                break;
            case 2:
                studentService.listStudents();
                break;
            case 3:
                searchStudent();
                break;
            case 4:
                deactivateStudent();
                break;
            case 5:
                return;
            default:
                System.out.println("Invalid menu option.");
        }
    }

    private static void addStudent() {
        String firstName = readRequiredText("First name: ");
        String lastName = readRequiredText("Last name: ");
        String email = readRequiredText("Email: ");
        String batch = readRequiredText("Batch: ");

        Student student = new Student(
                IdGenerator.getNextStudentId(),
                firstName,
                lastName,
                email,
                batch,
                true
        );
        studentService.addStudent(student);
        System.out.println("Student added successfully.");
    }

    private static void searchStudent() {
        int id = readPositiveInt("Enter student ID: ");
        Student student = studentService.findStudentById(id);
        student.getDisplayName();
    }

    private static void deactivateStudent() {
        int id = readPositiveInt("Enter student ID: ");
        studentService.deactivateStudent(id);
        System.out.println("Student deactivated successfully.");
    }

    private static void manageCourses() {
        System.out.println("\n--- Course Management ---");
        System.out.println("1. Add Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Search Course by ID");
        System.out.println("4. Activate/Deactivate Course");
        System.out.println("5. Back");

        int choice = readPositiveInt("Choose an option: ");
        switch (choice) {
            case 1:
                addCourse();
                break;
            case 2:
                courseService.listCourses();
                break;
            case 3:
                searchCourse();
                break;
            case 4:
                changeCourseStatus();
                break;
            case 5:
                return;
            default:
                System.out.println("Invalid menu option.");
        }
    }

    private static void searchCourse() {
        int id = readPositiveInt("Enter course ID: ");
        System.out.println(courseService.findCourseById(id));
    }

    private static void addCourse() {
        String courseName = readRequiredText("Course name: ");
        String description = readRequiredText("Description: ");
        int duration = readPositiveInt("Duration in weeks: ");

        Course course = new Course(
                IdGenerator.getNextCourseId(),
                courseName,
                description,
                duration,
                true
        );
        courseService.addCourse(course);
        System.out.println("Course added successfully.");
    }

    private static void changeCourseStatus() {
        int id = readPositiveInt("Enter course ID: ");
        String status = readRequiredText("Enter status (active/inactive): ").toLowerCase(Locale.ROOT);

        if (!status.equals("active") && !status.equals("inactive") && !status.equals("deactivate")) {
            throw new InvalidInputException("Status must be active or inactive.");
        }
        courseService.setCourseActive(id, status.equals("active"));
        System.out.println("Course status updated successfully.");
    }

    private static void manageEnrollments() {
        System.out.println("\n--- Enrollment Management ---");
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. View Enrollments for Student");
        System.out.println("3. Mark Enrollment as Completed");
        System.out.println("4. Cancel Enrollment");
        System.out.println("5. Back");

        int choice = readPositiveInt("Choose an option: ");
        switch (choice) {
            case 1:
                enrollStudent();
                break;
            case 2:
                viewStudentEnrollments();
                break;
            case 3:
                updateEnrollmentStatus(Enrollment.Status.COMPLETED);
                break;
            case 4:
                updateEnrollmentStatus(Enrollment.Status.CANCELLED);
                break;
            case 5:
                return;
            default:
                System.out.println("Invalid menu option.");
        }
    }

    private static void enrollStudent() {
        int studentId = readPositiveInt("Enter student ID: ");
        int courseId = readPositiveInt("Enter course ID: ");

        studentService.findStudentById(studentId);
        Course course = courseService.findCourseById(courseId);
        if (!course.isActive()) {
            throw new InvalidInputException("Cannot enroll in an inactive course.");
        }

        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,
                courseId
        );
        enrollmentService.addEnrollment(enrollment);
        System.out.println("Enrollment created successfully.");
    }

    private static void viewStudentEnrollments() {
        int studentId = readPositiveInt("Enter student ID: ");
        studentService.findStudentById(studentId);
        enrollmentService.listEnrollmentsForStudent(studentId);
    }

    private static void updateEnrollmentStatus(Enrollment.Status status) {
        int enrollmentId = readPositiveInt("Enter enrollment ID: ");
        enrollmentService.updateEnrollmentStatus(enrollmentId, status);
        System.out.println("Enrollment marked as " + status + ".");
    }

    private static int readPositiveInt(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine();
        if (!InputValidator.isPositiveInteger(input)) {
            throw new InvalidInputException("Please enter a positive integer.");
        }
        return Integer.parseInt(input.trim());
    }

    private static String readRequiredText(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine();
        if (!InputValidator.isNotBlank(input)) {
            throw new InvalidInputException("Input cannot be empty.");
        }
        return input.trim();
    }
}
