# CodeMistake Memory

### Learn from Errors. Improve with Every Attempt.

CodeMistake Memory is a Personal Coding Mistake Management and Learning System designed for students and beginner software developers.

The application helps users record coding mistakes, understand their causes, save corrected solutions, track repeated errors, and improve their programming skills through revision.

## Project Objectives

- Maintain a personal record of coding mistakes.
- Understand why programming errors occur.
- Store incorrect and corrected code.
- Identify frequently repeated mistakes.
- Improve programming knowledge through revision.
- Track personal coding improvement.

## Target Users

- Computer Science Students
- Beginner Programmers
- Beginner Software Developers

## Technologies Used

- **Programming Language:** Java
- **Database / Storage:** Text File (Initial Version)
- **Version Control:** Git and GitHub
- **IDE:** To be updated

## Project Structure

```text
CodeMistake-Memory/
│
├── data/
│   └── mistakes.txt
│
├── docs/
│   └── DAILY_PROGRESS.md
│
├── src/
│   ├── model/
│   │   └── Mistake.java
│   │
│   ├── repository/
│   │   └── MistakeRepository.java
│   │
│   ├── service/
│   │   └── MistakeService.java
│   │
│   ├── util/
│   │   └── InputUtil.java
│   │
│   ├── Main.java
│   └── MistakeTest.java
│
├── .gitignore
└── README.md
```

## Development Progress

### Day 1 — Project Setup and Model Creation

- Verified Java 24.0.2 and the Java compiler.
- Verified Git installation.
- Created the initial project structure.
- Implemented the `Mistake` model class.
- Compiled `Mistake.java` successfully.
- Tested object creation and getters using `MistakeTest.java`.

**Concepts practiced:** Java classes, objects, constructors, fields, getters, compilation, and testing.

**Status:** Completed.

### Day 2 — Console Menu and Project Preparation

- Created the interactive console menu in `Main.java`.
- Added menu options for adding, viewing, searching, statistics, and reviewing mistakes.
- Implemented integer input handling using `InputUtil.java`.
- Prepared the service and repository classes for future functionality.

**Concepts practiced:** Java methods, loops, conditional statements, switch-case, user input, and program structure.

**Status:** Initial implementation completed.

### Day 3 — Add a Coding Mistake

Implemented the Add Coding Mistake functionality.

**Features implemented:**

- Collect coding mistake details from the user.
- Accept programming language, topic, error type and error message.
- Store incorrect code, cause, corrected code and solution.
- Record difficulty level and tags.
- Automatically generate unique mistake IDs.
- Save mistake records in a text file.
- Preserve existing records when new mistakes are added.
- Automatically record the date of the mistake.

**Technical implementation:**

- `InputUtil.java` — Handles integer and string input.
- `Mistake.java` — Represents a coding mistake using object-oriented programming.
- `MistakeService.java` — Handles mistake creation and business logic.
- `MistakeRepository.java` — Saves mistake records into `data/mistakes.txt`.
- `Main.java` — Connects the Add Mistake feature to the application menu.

**Testing completed:**

- Successfully added the first mistake (ID: 1).
- Successfully added the second mistake (ID: 2).
- Verified automatic ID generation.
- Verified that existing records are preserved after restarting the application.

**Storage:** File-based storage using Java File Handling.

**Concepts practiced:** FileWriter, BufferedWriter, append mode, IOException, try-with-resources, LocalDate, and separation of responsibilities.

**Status:** Completed successfully.

### Day 4 — View All Mistakes

Implemented the View All Mistakes functionality.

**Features implemented:**

- Retrieve all saved coding mistakes from the text file.
- Display all mistake details, including ID, language, topic, error type, error message, incorrect code, cause, corrected code, solution, difficulty, tags, and date.
- Handle cases where no mistakes are available.
- Display the total number of saved mistakes.

**Technical implementation:**

- `MistakeRepository.java` — Reads and retrieves mistake records from `data/mistakes.txt`.
- `MistakeService.java` — Provides the method to retrieve all mistakes.
- `Main.java` — Displays all saved mistakes through the console menu.

**Testing completed:**

- Successfully retrieved and displayed three saved coding mistakes.
- Verified that all stored fields are displayed correctly.
- Verified the total mistake count.
- Tested the Add Mistake and View All Mistakes features successfully.

**Concepts practiced:** ArrayList, List, BufferedReader, FileReader, file handling, exception handling, and Java object creation.

**Status:** Completed successfully.

## Upcoming Development

- Day 5: Search Mistakes.
- Future: Statistics and repeated mistake tracking.
- Future: Revision Mode.
- Future: Smart search and filtering.
- Future: MySQL integration using JDBC.
- Future: Frontend and backend development.
- Future: Smart analytics and AI-based error explanations.

## Future Enhancements

- Personal coding progress dashboard.
- Repeated mistake analysis.
- Topic-wise performance tracking.
- Smart revision recommendations.
- AI-assisted error explanations.

## Project Goal

The goal of CodeMistake Memory is to help students and beginner developers convert their coding mistakes into learning opportunities.

**Learn from Errors. Improve with Every Attempt.**