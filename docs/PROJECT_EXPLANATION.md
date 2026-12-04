# LearnTrack

## Overview

LearnTrack is a console-based Student and Course Management System built with Core Java. It is designed for administrators to manage students, courses, and course enrollments through a terminal interface.

## Project Goal

The goal is to practice Java fundamentals and object-oriented programming while building a complete, menu-driven console application. The project deliberately avoids databases, concurrency, streams, frameworks, and heavy design patterns.

## Learning Objectives

- Compile and run Java applications using an IDE or terminal
- Understand JDK, JRE, JVM, bytecode, and Java packages
- Use primitive and reference types, variables, conditions, and loops
- Create classes and objects with constructors and encapsulation
- Demonstrate constructor overloading, inheritance, overriding, and basic polymorphism
- Use static variables and methods
- Store and retrieve objects with `ArrayList`
- Handle invalid input and application errors with exceptions
- Separate entity, service, UI, utility, and exception responsibilities

## Features

- Add, view, and search students by ID
- Deactivate students without deleting their records
- Add, view, and search courses by ID
- Activate or deactivate courses
- Enroll students in courses and view a student's enrollments
- Mark enrollments completed or cancelled
- Validate console input and report missing records with custom exceptions
- Store records in memory for the duration of the application session

## Package Structure

```text
com.airtribe.learntrack
├── entity       # Student, Course, and Enrollment models
├── service      # Business operations and application logic
├── ui           # Console menus and user interaction
├── exception    # Custom application exceptions
└── util         # ID generation and input validation helpers
```

## Core Packages

### entity

Defines the application's domain objects:

- `Student`
- `Course`
- `Enrollment`

### service

Coordinates application operations and enforces business rules:

- `StudentService`
- `CourseService`
- `EnrollmentService`

### ui

Contains the console interface and application entry point:

- `Main`

### exception

Contains domain-specific errors:

- `EntityNotFoundException`
- `InvalidInputException`

### util

Provides reusable helpers:

- `IdGenerator`
- `InputValidator`
