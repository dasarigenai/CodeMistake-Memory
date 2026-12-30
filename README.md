# CodeMistake Memory

### Learn from Errors. Improve with Every Attempt.

CodeMistake Memory is a Personal Coding Mistake Management and Learning System designed for students and beginner software developers.

It helps users record coding mistakes, understand their causes, store corrected solutions, and improve their programming skills through continuous learning and revision.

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
- **Database:** MySQL 8.0
- **Database Connectivity:** JDBC
- **JDBC Driver:** MySQL Connector/J 26.10.0
- **Version Control:** Git and GitHub
- **JDK Version:** Java 24.0.2

## Implemented Features

- Add a coding mistake with detailed information.
- Automatically generate unique mistake IDs.
- Store mistake records in MySQL database.
- Preserve previously saved database records.
- Automatically record the date.
- View all saved coding mistakes.
- Display all mistake details.
- Show the total number of saved mistakes.
- Handle empty records.
- Search mistakes by programming language, topic, or error type.
- Display matching search results and handle searches with no matches.
- Delete a coding mistake by its ID.
- Display a message when the entered mistake ID is not found.
- Show mistake counts grouped by programming language.
- Identify the most commonly used programming language.
- Review saved coding mistakes one by one.
- Display complete mistake details during review.
- Navigate to the next and previous mistakes.
- Handle first and last mistake navigation boundaries.
- Exit review mode without modifying saved records.
- Filter mistakes by programming language.
- Filter mistakes by topic.
- Filter mistakes by difficulty level.
- Apply multiple filters simultaneously.
- Display matching mistakes based on selected filters.
- Handle cases where no matching mistakes are found.
- Interactive Self-Review Mode.
- Hide correct solutions until requested.
- Reveal corrected code and solution explanations.
- Generate smart revision recommendations based on mistake difficulty.
- Prioritize Hard mistakes as High priority.
- Prioritize Medium mistakes as Medium priority.
- Prioritize Easy mistakes as Low priority.
- Detect repeated coding mistake patterns.
- Group mistakes by programming language, topic, and error type.
- Count occurrences of each mistake pattern.
- Analyze coding mistakes by difficulty level.
- Calculate the percentage of mistakes for each difficulty level.
- Identify the most common difficulty level.
- Analyze coding mistakes topic-wise.
- Identify topics with the most and fewest mistakes.
- Generate mistake-based learning insights.
- Identify topics that need more attention.
- Generate personalized learning suggestions.
- Recommend areas for regular revision.
- Connect Java application to MySQL using JDBC.
- Insert, retrieve, and delete mistake records using SQL.
- Use PreparedStatement for database operations.
- Manage database connections through a separate DatabaseConnection class.
- Migrate existing text-file records into MySQL.
- Prevent duplicate migration using existing mistake IDs.
- Retrieve a coding mistake by its ID.
- Update existing coding mistake records in MySQL.
- Preserve the original text file after migration.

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
├── lib/
│   └── mysql-connector-j-26.10.0.jar
│
├── src/
│   ├── database/
│   │   ├── DatabaseConnection.java
│   │   └── DataMigration.java
│   │
│   ├── model/
│   │   └── Mistake.java
│   │
│   ├── repository/
│   │   ├── MistakeRepository.java
│   │   └── MySQLMistakeRepository.java
│   │
│   ├── service/
│   │   └── MistakeService.java
│   │
│   ├── util/
│   │   └── InputUtil.java
│   │
│   ├── DatabaseTest.java
│   ├── MySQLRepositoryTest.java
│   └── Main.java
│
├── .gitignore
└── README.md
```

## How to Run the Project


### Prerequisites

- Java JDK 24 or later
- MySQL Server 8.0
- MySQL Connector/J
- Git (optional, for cloning)

### 1. Clone the Repository

```cmd
git clone https://github.com/dasarigenai/CodeMistake-Memory.git
```

### 2. Open the Project Folder

```cmd
cd CodeMistake-Memory
```

### 3. Configure MySQL Database

Open MySQL Shell and execute:

```sql
CREATE DATABASE IF NOT EXISTS codemistake_memory;

USE codemistake_memory;

CREATE TABLE mistakes (
    id INT PRIMARY KEY,
    language VARCHAR(100),
    topic VARCHAR(100),
    error_type VARCHAR(100),
    error_message TEXT,
    incorrect_code TEXT,
    cause TEXT,
    correct_code TEXT,
    solution TEXT,
    difficulty VARCHAR(50),
    tags TEXT,
    mistake_date VARCHAR(30)
);
```

### 4. Configure Database Password

In Windows CMD, enter:

```cmd
set /p DB_PASSWORD=Enter MySQL root password:
```

Enter your MySQL root password when prompted.

The password is stored only in the current CMD session.

### 5. Compile the Project

```cmd
javac -cp "lib\mysql-connector-j-26.10.0.jar;." -d . src\Main.java src\model\Mistake.java src\repository\MySQLMistakeRepository.java src\service\MistakeService.java src\util\InputUtil.java src\database\DatabaseConnection.java
```

### 6. Run the Application

```cmd
java -cp ".;lib\mysql-connector-j-26.10.0.jar" Main
```

**Note:** Start the MySQL Server before running the application. Run the commands from the project root directory. Keep the same CMD session active after setting `DB_PASSWORD`.
The `data/mistakes.txt` file is retained from the initial file-based version. The DataMigration utility migrates existing text-file records into MySQL while preventing duplicate records. The original text file is preserved.


## Development Progress

| Day | Development Task | Status |
|---|---|---|
| Day 1 | Project Setup and Model Creation | Completed |
| Day 2 | Console Menu and Input Handling | Completed |
| Day 3 | Add a Coding Mistake | Completed |
| Day 4 | View All Mistakes | Completed |
| Day 5 | Search Mistakes | Completed |
| Day 6 | Delete a Coding Mistake | Completed |
| Day 7 | View Statistics | Completed |
| Day 8 | Review My Mistakes | Completed |
| Day 9 | Smart Search & Filtering | Completed |
| Day 10 | Interactive Self-Review Mode | Completed |
| Day 11 | Smart Revision Recommendations | Completed |
| Day 12 | Repeated Mistake Detection | Completed |
| Day 13 | Mistake Severity Analysis | Completed |
| Day 14 | Topic-wise Performance Analysis | Completed |
| Day 15 | Mistake-Based Learning Insights | Completed |
| Day 16 | MySQL Database Integration using JDBC | Completed |
| Day 17 | MySQL CRUD Operations and Data Migration | Completed |
| Day 18 | MySQL Delete Operations and Full CRUD Testing | Completed |

### Day 16 – MySQL Database Integration

- Install and configure MySQL Server.
- Create the CodeMistake Memory database.
- Create the mistakes table.
- Add MySQL Connector/J to the project.
- Establish a JDBC connection using DatabaseConnection.
- Implement MySQLMistakeRepository.
- Insert and retrieve coding mistakes from MySQL.
- Implement database-based search, filtering, and deletion.
- Integrate MySQL repository with MistakeService.
- Test existing application features with MySQL storage.

### Day 17 – MySQL CRUD Operations and Data Migration

- Create a DataMigration utility to migrate existing text-file records into MySQL.
- Migrate five existing coding mistake records.
- Prevent duplicate records using mistake ID verification.
- Retrieve individual mistakes using their IDs.
- Implement update operations in MySQLMistakeRepository.
- Integrate update functionality into MistakeService.
- Add an Update Coding Mistake option to the application menu.
- Test updating an existing mistake and verify the changes in MySQL.
- Preserve the original text file after migration.


### Day 18 – MySQL Delete Operations and Full CRUD Testing

- Reviewed the existing MySQL delete operation in MySQLMistakeRepository.
- Verified delete functionality through MistakeService and Main.java.
- Compiled the application successfully with MySQL Connector/J.
- Created a temporary test record with Mistake ID 7.
- Successfully deleted the temporary record using menu option 6.
- Verified that the deleted record was no longer available.
- Confirmed that the original five records remained unchanged.
- Tested deletion of a non-existing ID and verified the error message.
- Validated the existing delete operation and its data integrity.

For detailed daily updates, see [DAILY_PROGRESS.md](docs/DAILY_PROGRESS.md).

## Upcoming Development

- Backend development using Spring Boot.
- Frontend development.
- Smart analytics and AI-based error explanations.
- Improved database management.

## Future Enhancements

- Personal coding progress dashboard.
- AI-assisted error explanations.
- Advanced learning analytics.
- Improved revision recommendations.

## Project Goal

The goal of CodeMistake Memory is to help students and beginner developers convert their coding mistakes into learning opportunities.

**Learn from Errors. Improve with Every Attempt.**