package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;

import java.util.ArrayList;

public class CourseService {
    private final ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        if (course == null) {
            throw new InvalidInputException("Course cannot be null.");
        }
        if (course.getId() <= 0 || course.getDurationInWeeks() <= 0) {
            throw new InvalidInputException("Course ID and duration must be positive.");
        }
        for (Course existingCourse : courses) {
            if (existingCourse.getId() == course.getId()) {
                throw new InvalidInputException("A course with ID " + course.getId() + " already exists.");
            }
        }
        courses.add(course);
    }

    public void removeCourse(Course course) {
        if (course == null || !courses.remove(course)) {
            throw new EntityNotFoundException("Course not found.");
        }
    }

    public Course findCourseById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course with ID " + id + " was not found.");
    }

    public void setCourseActive(int id, boolean active) {
        findCourseById(id).setActive(active);
    }

    public void listCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        for (Course course : courses) {
            System.out.println(course);
        }
    }
}
