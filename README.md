# LearnTrack

LearnTrack is a console-based Student and Course Management System written in Core Java. It allows an administrator to manage students, courses, and their enrollments.

## Features

- Add, list, search, and deactivate students without deleting their records
- Add, list, search, and activate/deactivate courses
- Enroll students in courses, view a student's enrollments, and complete or cancel enrollments
- In-memory storage using `ArrayList`
- Menu-driven console interface
- Custom exceptions and clear input-validation messages

Records are held in memory and reset when the application exits.

## Project Structure

```text
src/
└── com/airtribe/learntrack/
    ├── entity/
    ├── service/
    ├── ui/
    ├── exception/
    └── util/

docs/
├── Setup_Instructions.md
├── JVM_Basics.md
├── Design_Notes.md
└── PROJECT_EXPLANATION.md
```

## Requirements

- JDK 17 or another compatible JDK
- IntelliJ IDEA or a terminal with Java commands available

## Compile

From the project root:

```powershell
javac -d out (Get-ChildItem -Recurse -Filter "*.java" -Path src | ForEach-Object { $_.FullName })
```

In Bash or Git Bash:

```bash
javac -d out $(find src -name "*.java")
```

## Run

```bash
java -cp out com.airtribe.learntrack.ui.Main
```

In IntelliJ IDEA, open `src/com/airtribe/learntrack/ui/Main.java` and run the `main` method.

The `Main` class calls the services to perform menu operations. The services manage their corresponding entities in memory. `Student` and `Trainer` inherit common person details from `Person`.

## Documentation

- [Setup Instructions](docs/Setup_Instructions.md)
- [JVM Basics](docs/JVM_Basics.md)
- [Design Notes](docs/Design_Notes.md)
- [Project Explanation](docs/PROJECT_EXPLANATION.md)
