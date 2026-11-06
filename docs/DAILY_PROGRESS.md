# CodeMistake Memory — Daily Progress

## Day 1 — Project Setup and Java Model

**Goal:** Prepare the project and verify the initial data model.

**Tasks completed**
- [x] Opened the project in VS Code.
- [x] Verified Java and the Java compiler.
- [x] Verified Git installation.
- [x] Created the initial project structure.
- [x] Compiled Mistake.java.
- [x] Tested object creation and getters.
- [x] Updated README.md.

**Concepts practiced**
- Java classes and objects
- Constructors
- Getters and encapsulation
- Java compilation and testing

**Files worked on**
- src/model/Mistake.java
- src/MistakeTest.java
- README.md

**Next goal:** Build the interactive console menu and reusable input handling.

**Notes / errors encountered:** Add any errors you faced and how you fixed them.

## Day 2 — Interactive Menu

**Status:** Completed

### Work completed
- Implemented `InputUtil.java` to read integer input.
- Added input validation for non-numeric values.
- Created a menu in `Main.java` using a `do-while` loop.
- Used a `switch` statement to handle menu choices.
- Added placeholder options for adding, viewing, searching, statistics, and reviewing mistakes.
- Tested valid input, invalid numeric input, text input, and exit functionality.

### Concepts learned
- Java `Scanner`
- Input validation
- `do-while` loops
- `switch` statements
- Compiling and running Java programs from Windows Command Prompt

### Next step
Implement the functionality for adding a coding mistake and storing it in the application.

# CodeMistake Memory – Daily Development Log

## Day 3: Add a Coding Mistake

**Date:** 06 November 2026

**Status:** Completed

### 1. Objective

The objective of Day 3 was to implement the Add Coding Mistake functionality. Users should be able to enter their programming mistakes and save them permanently for future reference.

### 2. Features Developed

1. User input handling for mistake details.
2. Creation of Mistake objects.
3. Automatic generation of unique mistake IDs.
4. Saving mistake records into a text file.
5. Integration of the Add Mistake option with the main menu.
6. Automatic recording of the current date.

### 3. Files Created or Updated

| File | Work completed |
|---|---|
| `src/util/InputUtil.java` | Added `readString()` method |
| `src/repository/MistakeRepository.java` | Implemented file storage and ID generation |
| `src/service/MistakeService.java` | Implemented mistake creation and business logic |
| `src/Main.java` | Connected Add Mistake functionality |
| `src/model/Mistake.java` | Used existing Mistake model |

### 4. Concepts Learned

- Java classes and objects
- Constructors and getters
- Encapsulation
- Java Collections and object handling (planned for upcoming features)
- File Handling
- `FileWriter` and `BufferedWriter`
- Append mode
- Try-with-resources
- Exception handling using IOException
- `LocalDate` for date management
- Separation of business logic and data storage

### 5. Testing and Results

**Test Case 1: Adding the First Mistake**

- Programming Language: Java
- Topic: OOPS
- Error Type: Semicolon
- Mistake ID generated: 1
- Result: Successfully saved.

**Test Case 2: Adding the Second Mistake**

- Programming Language: Java
- Topic: Loops
- Error Type: Logical
- Mistake ID generated: 2
- Result: Successfully saved.

**Test Case 3: Data Persistence**

- Restarted the application.
- Added another mistake.
- Verified that the previous record was preserved.
- Result: Passed.

**Test Case 4: Automatic ID Generation**

- First record received ID 1.
- Second record received ID 2.
- Result: Passed.

### 6. Storage Implementation

File used:

`data/mistakes.txt`

The application uses a pipe-separated text format to store mistake details.

Each record contains:

1. Mistake ID
2. Programming Language
3. Topic
4. Error Type
5. Error Message
6. Incorrect Code
7. Cause
8. Corrected Code
9. Solution
10. Difficulty
11. Tags
12. Date

### 7. Challenges and Solutions

**Challenge 1:** The application initially supported only integer input.

**Solution:** Added a `readString()` method to InputUtil to accept text input.

**Challenge 2:** Mistakes needed to be stored without deleting previous records.

**Solution:** Used `FileWriter` in append mode.

**Challenge 3:** Each mistake needed a unique ID.

**Solution:** Implemented `getNextId()` to read existing records and generate the next ID.

### 8. Final Outcome

The Add Coding Mistake functionality was successfully implemented and tested. Users can now enter coding mistake details, generate automatic IDs and save records permanently in a text file.

### 9. Next Day Plan

**Day 4 – View All Mistakes**

Planned tasks:
- Read all saved records.
- Display mistakes in a structured format.
- Show all mistake details.
- Handle empty storage files.
- Test multiple saved records.

**Day 3 Development: Successfully Completed.**