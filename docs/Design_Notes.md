# Design Notes

## Why `ArrayList` Instead of an Array

An array has a fixed size that must be managed manually. An `ArrayList` grows and shrinks dynamically, making it suitable for records that administrators add during a session.

The project uses `ArrayList` because it provides simple methods such as `add`, `set`, `remove`, and iteration.

## Static Members

`IdGenerator` has static counters and methods for generating student, course, and enrollment IDs. Static counters are shared by all uses of the utility, so IDs do not depend on creating an `IdGenerator` object.

`Main` also uses static references for its single console scanner and application services because the `main` method and menu handlers are static.

## Inheritance and Polymorphism

`Student` and `Trainer` extend `Person`, which stores common ID, name, and email fields. Constructors call `super(...)` to initialize those shared fields. `Student` overrides `getDisplayName()` to include student-specific details.

`StudentService.listStudents()` assigns each student to a `Person` reference and invokes `getDisplayName()` through that reference. Java dispatches to `Student`'s override at runtime, demonstrating polymorphism.

## Method Overloading

`StudentService` overloads `listStudents`: `listStudents()` displays all students, while `listStudents(boolean activeOnly)` can display only active students. `Student` also has constructors with and without an email argument.

## Type Conversion

The menu converts text input to an integer with `Integer.parseInt`; this is parsing, not casting. A widening conversion such as `int` to `double` can happen automatically, while narrowing a `double` to an `int` requires an explicit cast such as `(int) 4.8` and discards the fractional part.

## Separation of Concerns

- `entity` classes represent data and encapsulated state.
- `service` classes implement application operations and business rules.
- `ui` handles menus, prompts, and console output.
- `exception` classes represent application-specific error conditions.
- `util` classes provide reusable helpers such as ID generation and input validation.

This structure keeps `Main` focused on interaction and delegates record management to service classes.
