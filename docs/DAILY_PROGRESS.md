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
---

# Day 4: View All Mistakes

**Date:** 07 November 2026

**Status:** Completed

### 1. Objective

The objective of Day 4 was to implement the View All Mistakes functionality so users can retrieve and review all previously saved coding mistakes.

### 2. Features Developed

1. Retrieve all mistake records from the text file.
2. Convert stored records into Mistake objects.
3. Display all mistake details in the console.
4. Handle cases where no records are available.
5. Display the total number of saved mistakes.
6. Integrate the View All Mistakes functionality with the main menu.

### 3. Files Updated
-----------------------------------------------------------------------------------------------------------------------------
| File                                                         | Work completed                                             |
|--------------------------------------------------------------|------------------------------------------------------------|
| `src/repository/MistakeRepository.java`                      | Implemented `getAllMistakes()` to retrieve saved records   |
| `src/service/MistakeService.java`                            | Added a method to access all saved mistakes                |
| `src/Main.java`                                              | Integrated View All Mistakes with menu option 2            |
-----------------------------------------------------------------------------------------------------------------------------
### 4. Concepts Learned

- Java Collections
- `List` interface
- `ArrayList`
- `BufferedReader`
- `FileReader`
- `split()` method
- Reading text files line by line
- Creating objects from stored records
- Exception handling
- Separation of responsibilities between repository, service, and main classes

### 5. Implementation Details

The repository reads each line from `data/mistakes.txt` and splits the pipe-separated values into individual fields.

It then creates a `Mistake` object using the stored values and adds it to an `ArrayList`.

The service layer retrieves the list from the repository, and the main application displays the records.

### 6. Testing and Results

**Test Case 1: View Saved Mistakes**

- Selected menu option 2.
- Retrieved the previously saved records.
- Result: Successfully displayed all records.

**Test Case 2: Multiple Records**

- Verified three saved coding mistakes.
- Checked all 12 fields for each record.
- Result: Passed.

**Test Case 3: Total Mistake Count**

- Displayed the total number of saved mistakes.
- Result: Correctly displayed 3.

**Test Case 4: Add and View Integration**

- Added a new coding mistake.
- Generated mistake ID 3.
- Retrieved all three records using View All Mistakes.
- Result: Passed.

### 7. Challenges and Solutions

**Challenge 1:** The repository needed to retrieve multiple records instead of saving only one record.

**Solution:** Implemented `getAllMistakes()` using `BufferedReader` and `ArrayList`.

**Challenge 2:** Stored text records needed to be converted back into Java objects.

**Solution:** Used the `split()` method to separate fields and the `Mistake` constructor to recreate objects.

**Challenge 3:** An input exception occurred while reading string values.

**Solution:** Updated the input handling method and tested the Add Mistake functionality again successfully.

### 8. Final Outcome

The View All Mistakes functionality was successfully implemented and tested. The application can now save coding mistakes and retrieve all stored records for review.

### 9. Next Day Plan

**Day 5 – Search Mistakes**

Planned tasks:
- Search mistakes by programming language.
- Search mistakes by topic.
- Search mistakes by error type.
- Display matching records.
- Handle cases where no matching mistakes are found.

**Day 4 Development: Successfully Completed.**

# Day 5: Search Mistakes

### 1. Objective

The objective of Day 5 was to implement Search Mistakes functionality so users can find saved coding mistakes using a keyword.

### 2. Features Implemented

1. Search mistakes by programming language.
2. Search mistakes by topic.
3. Search mistakes by error type.
4. Display matching mistake IDs, languages, topics, and error types.
5. Display a message when no matching records are found.

### 3. Implementation Details

- Added searchMistakes(String keyword) to MistakeService.
- Retrieved saved records through MistakeRepository.
- Compared the keyword against language, topic, and error type without case sensitivity.
- Connected menu option 3 in Main.java to the search functionality.

### 4. Testing and Results

**Test Case 1: Search by Language**

- Keyword: java
- Expected matching records: 3
- Actual matching records: 3
- Result: Passed.

**Test Case 2: Search by Topic**

- Keyword: loops
- Expected matching records: 2
- Actual matching records: 2
- Result: Passed.

**Compilation:** Successful with no compiler errors.

### 5. Final Outcome

The Search Mistakes functionality was successfully implemented and tested. Users can now search saved mistakes by language, topic, or error type.

### 6. Next Day Plan

**Day 6 – Delete Mistakes**

Planned tasks:
- Display available mistakes with their IDs.
- Accept a mistake ID from the user.
- Delete the selected mistake from the text file.
- Display a success message after deletion.
- Handle invalid mistake IDs.
- Verify that remaining records are preserved.

**Day 5 Development: Successfully Completed.**

---

# Day 6: Delete a Coding Mistake

### 1. Objective

The objective of Day 6 was to implement Delete Mistake functionality so users can remove unwanted coding mistake records using their unique IDs.

### 2. Features Implemented

1. Display available mistakes with their IDs.
2. Accept the mistake ID from the user.
3. Delete the selected record from the text file.
4. Preserve all other mistake records.
5. Display a success message after deletion.
6. Handle invalid mistake IDs.

### 3. Implementation Details

- Added `deleteMistake(int id)` to MistakeRepository.
- Used `getAllMistakes()` to retrieve existing records.
- Rewrote the storage file without the selected record.
- Added a delete method to MistakeService.
- Integrated Delete Mistake with menu option 6 in Main.java.

### 4. Testing and Results

**Test Case 1: Delete Existing Mistake**

- Selected menu option 6.
- Entered mistake ID 2.
- Result: Successfully deleted.

**Test Case 2: Verify Deletion**

- Selected menu option 2.
- Confirmed that ID 2 was no longer displayed.
- Confirmed that IDs 1 and 3 remained.
- Result: Passed.

**Test Case 3: Invalid Mistake ID**

- Entered mistake ID 99.
- Result: Displayed "Mistake ID not found!"

**Test Case 4: Compilation**

- Compiled all Java source files.
- Result: Successful with no compiler errors.

### 5. Concepts Learned

- Java methods and return values
- Boolean conditions
- Enhanced for loop
- File rewriting using FileWriter
- Record filtering
- Exception handling
- Repository and service layer integration

### 6. Final Outcome

The Delete Coding Mistake functionality was successfully implemented and tested. Users can now delete unwanted coding mistakes using their IDs while preserving the remaining records.
---

# Day 7: View Statistics

### 1. Objective

The objective of Day 7 was to implement View Statistics functionality to display useful information about saved coding mistakes.

### 2. Features Implemented

1. Display the total number of saved mistakes.
2. Show mistake counts grouped by programming language.
3. Identify the most common programming language.
4. Display a message when no mistakes are available.

### 3. Implementation Details

- Added `getTotalMistakes()` to MistakeService.
- Implemented `getMistakesByLanguage()` using HashMap.
- Added `getMostCommonLanguage()` to identify the language with the highest mistake count.
- Integrated View Statistics with menu option 4 in Main.java.
- Used Map and Map.Entry to process language-wise counts.

### 4. Testing and Results

**Test Case 1: Total Mistakes**

- Selected menu option 4.
- Actual total mistakes: 2.
- Result: Passed.

**Test Case 2: Language-wise Count**

- Programming Language: Java.
- Actual count: 2.
- Result: Passed.

**Test Case 3: Most Common Language**

- Expected: java.
- Actual: java.
- Result: Passed.

**Test Case 4: Compilation**

- Compiled all Java source files.
- Result: Successful with no compiler errors.

### 5. Concepts Learned

- Java Map interface.
- HashMap.
- Map.Entry.
- `getOrDefault()` method.
- Counting elements using loops.
- Finding the maximum value.
- Exception handling.

### 6. Final Outcome

The View Statistics functionality was successfully implemented and tested. Users can now view the total number of saved coding mistakes, language-wise counts, and the most common programming language.

**Day 7 Development: Successfully Completed.**
---

# Day 8: Review My Mistakes

**Status:** Completed

### 1. Objective

The objective of Day 8 was to implement Review My Mistakes functionality so users can review their previously saved coding mistakes one by one.

### 2. Features Implemented

1. Retrieve all saved coding mistakes.
2. Display complete mistake details during review.
3. Navigate to the next mistake.
4. Navigate to the previous mistake.
5. Handle first and last mistake navigation boundaries.
6. Exit review mode without modifying saved records.

### 3. Implementation Details

- Used the existing `getAllMistakes()` method from MistakeService.
- Implemented `reviewMistakes()` in Main.java.
- Used a while loop to navigate through saved mistakes.
- Integrated Review My Mistakes with menu option 5.

### 4. Testing and Results

**Test Case 1: Review First Mistake**
- Selected menu option 5.
- First saved mistake was displayed.
- Result: Passed.

**Test Case 2: Next Mistake**
- Selected option 1.
- Second saved mistake was displayed.
- Result: Passed.

**Test Case 3: Last Mistake Boundary**
- Attempted to move beyond the last mistake.
- Displayed the appropriate message.
- Result: Passed.

**Test Case 4: Previous Mistake**
- Selected option 2.
- Previous mistake was displayed.
- Result: Passed.

**Test Case 5: Exit Review**
- Selected option 0.
- Returned to the main menu.
- Result: Passed.

**Test Case 6: Compilation**
- Compiled all Java source files.
- Result: Successful with no compiler errors.

### 5. Concepts Learned

- Java while loop
- List and ArrayList
- List indexing
- Conditional statements
- Menu-driven navigation
- Boundary checking

### 6. Final Outcome

The Review My Mistakes functionality was successfully implemented and tested. Users can now review saved coding mistakes one by one, navigate between records, and revisit corrected solutions without modifying stored data.

**Day 8 Development: Successfully Completed.**
---

# Day 9: Smart Search & Filtering

**Status:** Completed

### 1. Objective

The objective of Day 9 was to enhance the existing search functionality by allowing users to filter saved coding mistakes using programming language, topic, and difficulty.

### 2. Features Implemented

1. Filter mistakes by programming language.
2. Filter mistakes by topic.
3. Filter mistakes by difficulty level.
4. Apply multiple filters simultaneously.
5. Display matching mistakes based on selected filters.
6. Handle cases where no matching mistakes are found.
7. Allow users to skip filters by leaving fields empty.

### 3. Implementation Details

- Added `filterMistakes()` to MistakeService.
- Used the existing `getAllMistakes()` repository functionality.
- Implemented language, topic, and difficulty matching.
- Used case-insensitive comparisons.
- Combined all selected filters using conditional statements.
- Integrated Filter Mistakes with menu option 7 in Main.java.

### 4. Testing and Results

**Test Case 1: Filter by Language**
- Language: java
- Actual matching records: 2
- Result: Passed.

**Test Case 2: Filter by Topic**
- Topic: oops
- Actual matching records: 1
- Result: Passed.

**Test Case 3: Filter by Difficulty**
- Difficulty: easy
- Actual matching records: 2
- Result: Passed.

**Test Case 4: Combined Filters**
- Language: java
- Topic: oops
- Difficulty: easy
- Actual matching records: 1
- Result: Passed.

**Test Case 5: No Matching Results**
- Language: python
- Topic: arrays
- Difficulty: hard
- Result: Displayed "No matching mistakes found!"

**Test Case 6: Compilation**
- Compiled all Java source files.
- Result: Successful with no compiler errors.

### 5. Concepts Learned

- Java methods and parameters
- ArrayList and List
- Enhanced for loop
- Boolean conditions
- Logical AND operator
- String `equalsIgnoreCase()` method
- Multiple-condition filtering
- Handling empty input values

### 6. Final Outcome

The Smart Search & Filtering functionality was successfully implemented and tested. Users can now filter saved coding mistakes by language, topic, and difficulty, individually or together.

**Day 9 Development: Successfully Completed.**
---

# Day 10: Interactive Self-Review Mode

**Status:** Completed

### 1. Objective

The objective of Day 10 was to improve the existing Review My Mistakes feature by introducing an interactive self-review system. Users can think about their mistakes before revealing the correct solution.

### 2. Features Implemented

1. Display mistake details and incorrect code first.
2. Hide the correct code and solution initially.
3. Reveal the correct solution only when requested.
4. Navigate to the next mistake.
5. Navigate to the previous mistake.
6. Exit the self-review mode.

### 3. Implementation Details

- Improved the existing `reviewMistakes()` method in Main.java.
- Added an option to reveal the correct solution.
- Displayed the incorrect code before revealing the answer.
- Used menu choices for solution reveal and navigation.
- Reused the existing MistakeService and InputUtil functionality.

### 4. Testing and Results

**Test Case 1: Initial Review**
- Displayed mistake details and incorrect code.
- Correct solution remained hidden.
- Result: Passed.

**Test Case 2: Reveal Correct Solution**
- Displayed correct code and solution explanation.
- Result: Passed.

**Test Case 3: Next Mistake**
- Successfully navigated to the next mistake.
- Result: Passed.

**Test Case 4: Previous Mistake**
- Successfully returned to the previous mistake.
- Result: Passed.

**Test Case 5: Exit Review**
- Successfully exited Self-Review Mode.
- Result: Passed.

**Test Case 6: Compilation**
- Compiled all Java source files successfully.
- Result: No compiler errors.

### 5. Concepts Learned

- Java methods and conditional statements
- While loops
- List indexing
- Interactive menu handling
- State management using variables
- Self-review and active recall concepts

### 6. Final Outcome

The Interactive Self-Review Mode was successfully implemented and tested. Users can now attempt to identify the correction themselves before revealing the correct code and solution.

**Day 10 Development: Successfully Completed.**
---

# Day 11: Smart Revision Recommendations

**Status:** Completed

### 1. Objective

The objective of Day 11 was to implement Smart Revision Recommendations so users can identify which coding mistakes should be revised first based on their difficulty level.

### 2. Features Implemented

1. Retrieve all saved coding mistakes.
2. Sort mistakes based on difficulty.
3. Give Hard mistakes High revision priority.
4. Give Medium mistakes Medium revision priority.
5. Give Easy mistakes Low revision priority.
6. Display recommendations in priority order.
7. Handle cases where no mistakes are available.

### 3. Implementation Details

- Added `getRevisionRecommendations()` to MistakeService.
- Implemented difficulty-based sorting.
- Added `getDifficultyPriority()` to assign priority values.
- Integrated Smart Revision Recommendations with menu option 8 in Main.java.
- Added `showRevisionRecommendations()` to display the recommendations.

### 4. Testing and Results

**Test Case 1: Hard Difficulty**
- Added a Hard difficulty mistake.
- Result: Displayed first with High priority.
- Result: Passed.

**Test Case 2: Medium Difficulty**
- Added a Medium difficulty mistake.
- Result: Displayed after Hard with Medium priority.
- Result: Passed.

**Test Case 3: Easy Difficulty**
- Verified existing Easy mistakes.
- Result: Displayed after Hard and Medium with Low priority.
- Result: Passed.

**Test Case 4: Priority Ordering**
- Verified the order: Hard → Medium → Easy.
- Result: Passed.

**Test Case 5: Compilation**
- Compiled all Java source files successfully.
- Result: No compiler errors.

### 5. Concepts Learned

- Java ArrayList
- Comparator and sorting
- Lambda expressions
- Custom sorting logic
- Conditional statements
- Method integration
- Priority-based recommendations

### 6. Final Outcome

The Smart Revision Recommendations feature was successfully implemented and tested. Users can now identify and prioritize coding mistakes for revision based on their difficulty levels.

**Day 11 Development: Successfully Completed.**
---

# Day 12: Repeated Mistake Detection

**Status:** Completed

### 1. Objective

The objective of Day 12 was to implement Repeated Mistake Detection so users can identify coding mistakes that occur repeatedly based on programming language, topic, and error type.

### 2. Features Implemented

1. Retrieve all saved coding mistakes.
2. Group mistakes based on programming language, topic, and error type.
3. Count the occurrences of each mistake pattern.
4. Identify patterns that occur more than once.
5. Display repeated mistake patterns and their occurrence counts.
6. Display a message when no repeated mistakes are found.

### 3. Implementation Details

- Added `getRepeatedMistakes()` to MistakeService.
- Used HashMap to count mistake pattern occurrences.
- Combined language, topic, and error type to identify matching patterns.
- Filtered patterns with more than one occurrence.
- Integrated Repeated Mistake Detection with menu option 9 in Main.java.
- Added `showRepeatedMistakes()` to display the results.

### 4. Testing and Results

**Test Case 1: No Repeated Mistakes**

- Selected menu option 9.
- Verified the application displayed "No repeated mistakes found!"
- Result: Passed.

**Test Case 2: Add a Repeated Mistake**

- Added a new mistake with:
  - Language: java
  - Topic: arrays
  - Error Type: logical
- Mistake ID generated: 6
- Result: Successfully saved.

**Test Case 3: Detect Repeated Pattern**

- Existing matching mistake ID: 4.
- New matching mistake ID: 6.
- Expected occurrences: 2.
- Actual occurrences: 2.
- Result: Passed.

**Test Case 4: Total Repeated Patterns**

- Expected repeated patterns: 1.
- Actual repeated patterns: 1.
- Result: Passed.

**Test Case 5: Compilation**

- Compiled all Java source files successfully.
- Result: No compiler errors.

### 5. Concepts Learned

- Java Map interface.
- HashMap.
- Map.Entry.
- `getOrDefault()` method.
- Counting occurrences using loops.
- Grouping records using combined keys.
- Filtering repeated patterns.
- Exception handling.

### 6. Final Outcome

The Repeated Mistake Detection feature was successfully implemented and tested. Users can now identify recurring coding mistake patterns based on programming language, topic, and error type, helping them recognize areas that need more practice.

**Day 12 Development: Successfully Completed.**
---

# Day 13: Mistake Severity Analysis

**Status:** Completed

### 1. Objective

The objective of Day 13 was to implement Mistake Severity Analysis to help users understand the distribution of their coding mistakes based on difficulty levels.

### 2. Features Implemented

1. Count mistakes based on Easy, Medium, and Hard difficulty levels.
2. Calculate the percentage of mistakes for each difficulty level.
3. Identify the most common difficulty level.
4. Display all difficulty levels when there is a tie.
5. Handle cases where no mistakes are available for analysis.

### 3. Implementation Details

- Added `getMistakesByDifficulty()` to MistakeService.
- Used HashMap to group mistakes by difficulty.
- Counted the occurrences of each difficulty level.
- Calculated percentages using the total number of mistakes.
- Implemented logic to identify the highest mistake count.
- Handled ties when multiple difficulty levels have the same count.
- Integrated Mistake Severity Analysis with menu option 10 in Main.java.
- Added `showMistakeSeverityAnalysis()` to display the severity report.

### 4. Testing and Results

**Test Case 1: Difficulty-wise Count**

- Hard mistakes: 1.
- Medium mistakes: 2.
- Easy mistakes: 2.
- Result: Passed.

**Test Case 2: Percentage Calculation**

- Hard: 20.00%.
- Medium: 40.00%.
- Easy: 40.00%.
- Result: Passed.

**Test Case 3: Most Common Difficulty**

- Medium and Easy both had the highest count of 2.
- Both difficulty levels were displayed.
- Result: Passed.

**Test Case 4: Compilation**

- Compiled all Java source files successfully.
- Result: No compiler errors.

### 5. Concepts Learned

- Java Map interface.
- HashMap.
- Map.Entry.
- `getOrDefault()` method.
- Percentage calculation.
- Finding maximum values.
- Handling tied maximum values.
- Conditional statements and loops.

### 6. Final Outcome

The Mistake Severity Analysis feature was successfully implemented and tested. Users can now understand the difficulty distribution of their coding mistakes through counts, percentages, and the most common difficulty level.

**Day 13 Development: Successfully Completed.**
---

# Day 14: Topic-wise Performance Analysis

**Status:** Completed

### 1. Objective

The objective of Day 14 was to implement Topic-wise Performance Analysis so users can understand which programming topics contain the most and fewest coding mistakes.

### 2. Features Implemented

1. Count coding mistakes topic-wise.
2. Display the number of mistakes for each topic.
3. Identify the topic with the most mistakes.
4. Identify the topic with the fewest mistakes.
5. Display all topics when multiple topics have the same count.
6. Handle cases where no mistakes are available for analysis.

### 3. Implementation Details

- Added `getMistakesByTopic()` to MistakeService.
- Used HashMap to group mistakes by topic.
- Counted the occurrences of each topic.
- Implemented logic to identify the highest and lowest mistake counts.
- Handled ties when multiple topics have the same count.
- Integrated Topic-wise Performance Analysis with menu option 11 in Main.java.
- Added `showTopicWisePerformance()` to display the analysis report.

### 4. Testing and Results

**Test Case 1: Topic-wise Count**

- Arrays: 2 mistakes.
- Strings: 1 mistake.
- OOPS: 1 mistake.
- Loops: 1 mistake.
- Result: Passed.

**Test Case 2: Most Mistakes**

- Expected: Arrays.
- Actual: Arrays (2 mistakes).
- Result: Passed.

**Test Case 3: Fewest Mistakes**

- Strings, OOPS, and Loops each had 1 mistake.
- All three topics were displayed.
- Result: Passed.

**Test Case 4: Compilation**

- Compiled all Java source files successfully.
- Result: No compiler errors.

### 5. Concepts Learned

- Java Map interface.
- HashMap.
- Map.Entry.
- `getOrDefault()` method.
- Counting occurrences using loops.
- Finding maximum and minimum values.
- Handling tied maximum and minimum values.
- Exception handling.

### 6. Final Outcome

The Topic-wise Performance Analysis feature was successfully implemented and tested. Users can now understand their coding performance across different topics and identify areas that need more practice.

**Day 14 Development: Successfully Completed.**
---

# Day 15: Mistake-Based Learning Insights

**Status:** Completed

### 1. Objective

The objective of Day 15 was to implement Mistake-Based Learning Insights to help users understand their coding mistakes and receive personalized suggestions for improving their programming skills.

### 2. Features Implemented

1. Generate learning insights from saved coding mistakes.
2. Identify topics that need more attention.
3. Analyze mistakes based on difficulty level.
4. Detect repeated mistakes for revision.
5. Generate personalized learning suggestions.
6. Recommend areas for regular practice and revision.

### 3. Implementation Details

- Added `showLearningInsights()` method in Main.java.
- Retrieved all saved coding mistakes.
- Used `getMistakesByTopic()` to identify topics needing attention.
- Used `getMistakesByDifficulty()` to analyze difficulty distribution.
- Used `getRepeatedMistakes()` to identify repeated mistake patterns.
- Generated learning suggestions based on the analysis.
- Integrated Mistake-Based Learning Insights with menu option 12.
- Handled cases where no mistakes are available.

### 4. Testing and Results

**Test Case 1: Total Mistakes**

- Expected: Display the total number of saved mistakes.
- Actual: Total Mistakes: 5.
- Result: Passed.

**Test Case 2: Topics Needing Attention**

- Expected: Identify the topic with the highest mistake count.
- Actual: Arrays (2 mistakes).
- Result: Passed.

**Test Case 3: Difficulty Analysis**

- Expected: Display mistakes grouped by difficulty.
- Actual: Hard: 1, Medium: 2, Easy: 2.
- Result: Passed.

**Test Case 4: Personalized Learning Suggestions**

- Expected: Display suggestions based on topic, difficulty, and repeated mistakes.
- Actual: Four learning suggestions were displayed.
- Result: Passed.

**Test Case 5: Compilation**

- Compiled all Java source files successfully.
- Result: No compiler errors.

### 5. Concepts Learned

- Java Map interface.
- HashMap and Map.Entry.
- Retrieving data from service methods.
- Finding maximum values.
- Conditional statements and loops.
- Combining multiple analysis methods.
- Generating personalized learning suggestions.
- Exception handling.

### 6. Final Outcome

The Mistake-Based Learning Insights feature was successfully implemented and tested. Users can now identify topics that need improvement, understand their mistake patterns, analyze difficulty levels, and receive personalized learning suggestions.

**Day 15 Development: Successfully Completed.**
---

# Day 16: MySQL Database Integration Using JDBC

**Date:** 25 December 2026

**Status:** Completed

### 1. Objective

The objective of Day 16 was to integrate MySQL database storage into CodeMistake Memory using JDBC, replacing the text-file repository for current application operations.

### 2. Features Implemented

1. Installed and configured MySQL Server.
2. Created the `codemistake_memory` database.
3. Created the `mistakes` table with 12 columns.
4. Added MySQL Connector/J to the project.
5. Established a database connection using JDBC.
6. Implemented `DatabaseConnection.java`.
7. Created `MySQLMistakeRepository.java`.
8. Implemented database operations for inserting, retrieving, and deleting mistakes.
9. Integrated MySQL repository with `MistakeService.java`.
10. Updated exception handling to use `SQLException`.

### 3. Implementation Details

- Used JDBC to connect Java with MySQL.
- Configured the database connection using `DriverManager`.
- Used an environment variable named `DB_PASSWORD` for database credentials.
- Used `PreparedStatement` for SQL operations.
- Used `ResultSet` to retrieve database records.
- Implemented automatic mistake ID generation using database records.
- Connected the service layer to `MySQLMistakeRepository`.

### 4. Testing and Results

**Test Case 1: Database Connection**

- Connected Java application to MySQL.
- Result: Successfully connected to `codemistake_memory`.

**Test Case 2: Insert Mistake**

- Added a Java Arrays mistake.
- Generated Mistake ID: 1.
- Result: Successfully inserted into MySQL.

**Test Case 3: View All Mistakes**

- Retrieved the saved mistake from MySQL.
- Verified all 12 fields.
- Result: Passed.

**Test Case 4: Search Mistakes**

- Keyword: Arrays.
- Matching records: 1.
- Result: Passed.

**Test Case 5: Statistics**

- Total Mistakes: 1.
- Java: 1.
- Most Common Language: Java.
- Result: Passed.

**Test Case 6: Self Review**

- Verified mistake details, solution reveal, and navigation.
- Result: Passed.

**Test Case 7: Filter Mistakes**

- Language: Java.
- Topic: Arrays.
- Difficulty: Easy.
- Matching records: 1.
- Result: Passed.

**Test Case 8: Smart Revision Recommendations**

- Verified the Easy-level mistake was displayed with Low priority.
- Result: Passed.

**Test Case 9: Repeated Mistake Detection**

- Verified the no-repeated-mistakes message.
- Result: Passed.

**Test Case 10: Severity Analysis**

- Easy: 1 (100%).
- Result: Passed.

**Test Case 11: Topic-wise Performance Analysis**

- Arrays: 1 mistake.
- Result: Passed.

**Test Case 12: Learning Insights**

- Verified topic attention, difficulty analysis, and learning suggestions.
- Result: Passed.

**Test Case 13: Delete Mistake**

- Deleted Mistake ID 1.
- Verified using `SELECT * FROM mistakes;`.
- Result: Successfully deleted; database returned an empty set.

**Test Case 14: Compilation**

- Compiled the application with MySQL Connector/J.
- Result: Successful with no compiler errors.

### 5. Concepts Learned

- MySQL database management.
- JDBC architecture.
- JDBC connections.
- `DriverManager`.
- `PreparedStatement`.
- `ResultSet`.
- SQL INSERT, SELECT, and DELETE operations.
- Database repository pattern.
- Environment variables for credentials.
- SQLException handling.
- Java and MySQL integration.

### 6. Final Outcome

MySQL database integration was successfully implemented and tested. CodeMistake Memory can now connect to MySQL and perform database operations through JDBC. Existing application features were tested using MySQL storage.

The original text-file repository and data file were retained.

**Day 16 Development: Successfully Completed.**

---

# Day 17: MySQL CRUD Operations and Data Migration

**Date:** 26 December 2026

**Status:** Completed

### 1. Objective

The objective of Day 17 was to migrate existing coding mistake records from the text file into MySQL and implement update functionality for existing database records.

### 2. Features Implemented

1. Created a `DataMigration.java` utility.
2. Migrated five existing coding mistake records from the text file into MySQL.
3. Prevented duplicate migration using existing mistake ID verification.
4. Retrieved individual coding mistakes using their IDs.
5. Implemented the update operation in `MySQLMistakeRepository`.
6. Integrated update functionality into `MistakeService`.
7. Added Update Coding Mistake as menu option 13.
8. Preserved the original text file after migration.

### 3. Implementation Details

- Used `MistakeRepository` to retrieve existing text-file records.
- Used `MySQLMistakeRepository` to insert records into MySQL.
- Implemented `existsById()` to check whether a mistake ID already exists.
- Skipped records that were already available in the database.
- Implemented `getMistakeById()` to retrieve an individual record.
- Used SQL UPDATE with `PreparedStatement` to modify existing records.
- Added `updateMistake()` methods in the repository and service layers.
- Integrated the update operation into `Main.java` through menu option 13.

### 4. Testing and Results

**Test Case 1: Initial Data Migration**

- Records found in text file: 5.
- Successfully migrated: 5.
- Skipped: 0.
- Result: Passed.

**Test Case 2: Duplicate Migration Prevention**

- Executed the migration utility again.
- Existing records: 5.
- Migrated: 0.
- Skipped: 5.
- Result: Passed.

**Test Case 3: Retrieve Individual Mistake**

- Retrieved an existing mistake using its ID.
- Result: Passed.

**Test Case 4: Update Existing Mistake**

- Selected menu option 13.
- Updated Mistake ID: 4.
- Result: Successfully updated in MySQL.

**Test Case 5: Verify Updated Record**

- Retrieved all mistakes using menu option 2.
- Verified the updated details for Mistake ID 4.
- Confirmed that the original ID and date were preserved.
- Total database records remained 5.
- Result: Passed.

**Test Case 6: Preserve Original Text File**

- Verified that `data/mistakes.txt` still contains the original five records.
- Result: Passed.

**Test Case 7: Compilation**

- Compiled the application with MySQL Connector/J.
- Result: Successful with no compiler errors.

### 5. Concepts Learned

- Java file-to-database migration.
- JDBC database operations.
- SQL SELECT and UPDATE statements.
- `PreparedStatement`.
- Duplicate record prevention.
- Retrieving records using primary keys.
- Repository and service layer integration.
- Database record verification.
- Data preservation.

### 6. Final Outcome

The MySQL data migration and update functionality were successfully implemented and tested. Five existing text-file records were migrated into MySQL, duplicate migration was prevented, and existing coding mistakes can now be updated through the application menu.

The original text file was preserved without deletion.

**Day 17 Development: Successfully Completed.**

---

# Day 18: MySQL Delete Operations and Full CRUD Testing

**Date:** 30 December 2026

**Status:** Completed

## 1. Objective

The objective of Day 18 was to verify the existing MySQL delete operation and test the application's CRUD workflow.

## 2. Features Verified

- Reviewed the existing delete functionality in MySQLMistakeRepository.
- Verified delete operation integration through MistakeService.
- Confirmed that Main.java menu option 6 invokes the delete operation.
- Tested deletion of an existing mistake using its ID.
- Verified handling of a non-existing mistake ID.
- Confirmed that remaining database records were preserved.

## 3. Implementation Details

- Reviewed the existing `deleteMistake(int id)` method.
- Verified the SQL DELETE statement using JDBC PreparedStatement.
- Confirmed that `executeUpdate()` determines whether a record was deleted.
- Verified that the repository returns true when a record is deleted and false when no matching ID exists.
- No duplicate delete method or menu option was required because the functionality was already implemented.

## 4. Testing and Results

### Test Case 1: View Existing Records

- Selected menu option 2.
- Verified records with IDs 1, 3, 4, 5, and 6.
- Total records: 5.
- Result: Passed.

### Test Case 2: Add Temporary Test Record

- Added a temporary record for delete testing.
- Generated Mistake ID: 7.
- Result: Successfully added.

### Test Case 3: Delete Existing Record

- Selected menu option 6.
- Entered Mistake ID 7.
- Result: Mistake deleted successfully.

### Test Case 4: Verify Deletion

- Viewed all records again.
- Confirmed that ID 7 was no longer displayed.
- Confirmed that IDs 1, 3, 4, 5, and 6 remained.
- Total records: 5.
- Result: Passed.

### Test Case 5: Delete Non-existing Record

- Attempted to delete ID 7 again.
- Result: Displayed "Mistake ID not found!"

### Test Case 6: Compilation

- Compiled the application with MySQL Connector/J.
- Result: Successful with no compiler errors.

## 5. Concepts Learned

- SQL DELETE statement.
- JDBC PreparedStatement.
- executeUpdate() return value.
- Boolean result handling.
- MySQL CRUD operation testing.
- Data integrity and preservation.
- Repository and service layer integration.

## 6. Final Outcome

The existing MySQL delete functionality was successfully verified. The application correctly deletes an existing record, preserves other records, and handles non-existing IDs.

Together with the previously verified Create, Read, and Update operations, the complete CRUD workflow has been validated.

**Day 18 Development: Successfully Completed.**

---

# Day 19: MySQL Repository Improvements and Testing

**Date:** 30 December 2026

**Status:** Completed

## 1. Objective

The objective of Day 19 was to improve MySQL repository queries, review database resource handling, and verify database operations through the CodeMistake Memory application.

## 2. Improvements Implemented

1. Updated the INSERT query to specify column names explicitly.
2. Replaced `SELECT *` with explicit column names in `getMistakeById()`.
3. Replaced `SELECT *` with explicit column names in `getAllMistakes()`.
4. Reviewed JDBC resource management.
5. Verified the existing PreparedStatement implementation.
6. Retained try-with-resources for automatic resource closing.

## 3. Implementation Details

- Updated the INSERT SQL statement in `MySQLMistakeRepository.java`.
- Specified all 12 database columns explicitly.
- Improved SELECT queries to retrieve only the required columns.
- Reviewed database connection and statement handling.
- Retained parameterized SQL queries using PreparedStatement.
- Kept database credentials protected through the `DB_PASSWORD` environment variable.

## 4. Testing and Results

**Test Case 1: Compilation**
- Compiled the application with MySQL Connector/J.
- Result: Successful with no compiler errors.

**Test Case 2: MySQL Connection**
- Connected the Java application to MySQL.
- Result: Passed.

**Test Case 3: View All Mistakes**
- Retrieved five existing records.
- Verified the displayed mistake details.
- Result: Passed.

**Test Case 4: Search Mistakes**
- Search keyword: arrays.
- Matching records: 2.
- Result: Passed.

**Test Case 5: Update Mistake**
- Selected menu option 13.
- Updated Mistake ID: 1.
- Result: Successfully updated.

**Test Case 6: Verify Updated Record**
- Restarted the application.
- Retrieved all records using menu option 2.
- Verified that the updated values were retained in MySQL.
- Total records remained 5.
- Result: Passed.

**Test Case 7: Repository Code Review**
- Reviewed INSERT, UPDATE, SELECT, DELETE, and ID-generation queries.
- Verified try-with-resources and PreparedStatement usage.
- Result: Passed.

## 5. Concepts Learned

- SQL INSERT statements with explicit column names.
- SQL SELECT queries.
- JDBC PreparedStatement.
- JDBC resource management.
- Try-with-resources.
- MySQL database testing.
- Data persistence.
- Repository code review.

## 6. Final Outcome

The MySQL repository queries were improved and the application was successfully compiled and tested. Database connection, record retrieval, searching, and updating were verified. Updated data remained available after restarting the application.

**Day 19 Development: Successfully Completed.**

---

# Day 20: MySQL Repository Error Handling and Input Validation

**Date:** 31 December 2026

**Status:** Completed

## 1. Objective

The objective of Day 20 was to improve input validation and error handling in the CodeMistake Memory application, particularly for MySQL database operations.

## 2. Improvements Implemented

1. Added positive integer validation for mistake IDs.
2. Added required string input validation.
3. Prevented empty values when adding coding mistakes.
4. Prevented empty values when updating coding mistakes.
5. Improved validation for Delete and Update operations.
6. Verified database connection and error handling.

## 3. Implementation Details

- Added `readPositiveInt()` to `InputUtil.java`.
- Added `readRequiredString()` to `InputUtil.java`.
- Updated Delete Mistake to accept only positive IDs.
- Updated Update Mistake to accept only positive IDs.
- Replaced optional string input with required input validation in Add and Update operations.
- Retained `readString()` for search and filter operations where empty input is allowed.
- Continued using the `DB_PASSWORD` environment variable for database credentials.

## 4. Testing and Results

**Test Case 1: Compilation**
- Compiled the application with MySQL Connector/J.
- Result: Successful with no compiler errors.

**Test Case 2: MySQL Database Connection**
- Verified the MySQL root login.
- Configured `DB_PASSWORD` in Windows CMD.
- Successfully connected the Java application to MySQL.
- Result: Passed.

**Test Case 3: Delete Invalid Negative ID**
- Entered Mistake ID: -1.
- Result: Displayed "Invalid ID! Please enter a positive number."
- Result: Passed.

**Test Case 4: Delete Zero ID**
- Entered Mistake ID: 0.
- Result: Displayed "Invalid ID! Please enter a positive number."
- Result: Passed.

**Test Case 5: Delete Non-existing ID**
- Entered Mistake ID: 999.
- Result: Displayed "Mistake ID not found!"
- Result: Passed.

**Test Case 6: Update Invalid Negative ID**
- Entered Mistake ID: -1.
- Result: Displayed "Invalid ID! Please enter a positive number."
- Result: Passed.

**Test Case 7: Update Zero ID**
- Entered Mistake ID: 0.
- Result: Displayed "Invalid ID! Please enter a positive number."
- Result: Passed.

**Test Case 8: Update Non-existing ID**
- Entered Mistake ID: 999.
- Result: Displayed "Mistake ID not found!"
- Result: Passed.

**Test Case 9: Empty Input Validation**
- Selected Add Coding Mistake.
- Pressed Enter without entering a programming language.
- Result: Displayed "Input cannot be empty! Please try again."
- Result: Passed.

## 5. Concepts Learned

- Java input validation.
- Positive integer validation.
- Required string validation.
- Scanner input handling.
- JDBC connection error handling.
- SQLException.
- Environment variables.
- Testing invalid and non-existing database IDs.

## 6. Final Outcome

Input validation was successfully improved and tested. The application now rejects non-positive mistake IDs and empty required fields. MySQL connectivity was restored and Delete and Update operations correctly handle non-existing IDs.

**Day 20 Development: Successfully Completed.**

## Day 21 — Database Connection Error Handling

**Goal:** Handle database connection failures safely during application startup.

**Tasks completed**
- Added database connection validation at application startup.
- Used try-with-resources to close the test connection automatically.
- Added a successful database connection message.
- Added a user-friendly database connection failure message.
- Prevented application startup when the database connection fails.
- Tested successful database connection.
- Tested missing DB_PASSWORD handling.

**Testing**
- [x] Application starts when MySQL connection succeeds.
- [x] Application exits when DB_PASSWORD is missing.
- [x] No sensitive credentials are displayed.
- [x] Compilation completed without errors.

**Status:** Completed


## Day 22 — Environment-Based Database Configuration

**Goal:** Remove hardcoded database credentials and improve configuration validation.

**Tasks completed**
- Removed hardcoded database URL.
- Removed hardcoded database username.
- Configured DB_URL environment variable.
- Configured DB_USER environment variable.
- Configured DB_PASSWORD environment variable.
- Added reusable getRequiredVariable() method.
- Added validation for missing and blank environment variables.
- Improved database connection failure message.

**Testing**
- [x] Compilation completed without errors.
- [x] Successful database connection tested.
- [x] Missing DB_URL test passed.
- [x] Missing DB_USER test passed.
- [x] Missing DB_PASSWORD test passed.
- [x] Application exits safely when configuration is missing.
- [x] Application starts successfully after restoring configuration.

**Status:** Completed
