# Student Course Management System

A simple console-based Java application built for **COS 201 – Programming I**
(Mid-Semester Lab Assessment) at MIVA Open University. It lets a student
record and manage the courses they are registered for in a semester.

## Features

1. Add Course
2. View All Courses
3. Search Course by Code
4. Compute Total Units
5. Save to File
6. Load from File
7. Exit Program

## Project Structure

```
StudentCourseManagement/
├── src/
│   ├── Main.java                    # Console menu / program entry point
│   ├── Course.java                  # Course model (encapsulation, string processing)
│   ├── CourseManager.java           # Business logic (add, search, save/load, recursion)
│   └── DuplicateCourseException.java# Custom checked exception
├── out/                             # Compiled .class files (generated)
└── README.md
```

## Requirements

- Java Development Kit (JDK) 17 or later

## How to Compile

```bash
cd src
javac *.java -d ../out
```

## How to Run

```bash
cd out
java Main
```

## Sample Session

```
==============================================
 STUDENT COURSE MANAGEMENT SYSTEM - COS 201
==============================================

MAIN MENU
1. Add Course
2. View All Courses
3. Search Course by Code
4. Compute Total Units
5. Save to File
6. Load from File
7. Exit Program
Enter your choice (1-7): 1
Enter course code (e.g. COS201): cos201
Enter course title: Programming I
Enter number of units (e.g. 3): 3
Course added successfully: COS201     | Programming I                       | 3 unit(s)
```

## Design Notes

- **Classes/objects:** `Course` models a single course; `CourseManager` owns
  the in-memory list and every operation performed on it; `Main` is the
  console UI layer.
- **Recursion:** `CourseManager.searchCourseByCode` and
  `CourseManager.computeTotalUnits` are both implemented recursively
  (helper methods `searchRecursive` / `totalUnitsRecursive`). The main
  menu (`Main.showMenu`) is also recursive — it re-displays itself after
  each action instead of using a `while` loop.
- **Iteration:** used for duplicate checking, displaying all courses, and
  re-prompting on invalid numeric input.
- **Exception handling:** a custom `DuplicateCourseException`, plus
  `NumberFormatException` and `IOException` handling around user input
  and file operations.
- **File I/O:** courses are saved to / loaded from a pipe-delimited text
  file (`courses.txt` by default) using `BufferedReader` / `BufferedWriter`.
- **String processing:** course codes are trimmed and upper-cased; course
  titles are trimmed and title-cased in `Course`'s constructor.

## Author

Levi John Favour
Submitted for COS 201 – Programming I, MIVA Open University.
