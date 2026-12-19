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
- **Storage:** Text File (Initial Version)
- **Version Control:** Git and GitHub
- **JDK Version:** Java 24.0.2

## Implemented Features

- Add a coding mistake with detailed information.
- Automatically generate unique mistake IDs.
- Store mistake records in a text file.
- Preserve previously saved records.
- Automatically record the date.
- View all saved coding mistakes.
- Display all mistake details.
- Show the total number of saved mistakes.
- Handle empty records.
- Search mistakes by programming language, topic, or error type.
- Display matching search results and handle searches with no matches.
- Delete a coding mistake by its ID.
- Preserve other records when deleting a mistake.
- Display a message when the entered mistake ID is not found.
- Display the total number of saved coding mistakes.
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
- Navigate between mistakes using Next and Previous.
- Generate smart revision recommendations based on mistake difficulty.
- Prioritize Hard mistakes as High priority.
- Prioritize Medium mistakes as Medium priority.
- Prioritize Easy mistakes as Low priority.
- Display coding mistakes in difficulty-based revision order.
- Detect repeated coding mistake patterns.
- Group mistakes by programming language, topic, and error type.
- Count occurrences of each mistake pattern.
- Display repeated patterns and their occurrence counts.
- Handle cases where no repeated mistakes are found.
- Analyze coding mistakes by difficulty level.
- Count Easy, Medium, and Hard mistakes.
- Calculate the percentage of mistakes for each difficulty level.
- Identify the most common difficulty level.
- Display all difficulty levels when there is a tie.
- Handle cases where no mistakes are available for severity analysis.
- Analyze coding mistakes topic-wise.
- Count mistakes for each programming topic.
- Identify topics with the most mistakes.
- Identify topics with the fewest mistakes.
- Display multiple topics when there is a tie.
- Handle cases where no mistakes are available for topic-wise analysis.
- Generate mistake-based learning insights.
- Identify topics that need more attention.
- Analyze mistakes by difficulty level.
- Generate personalized learning suggestions.
- Recommend areas for regular revision.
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
│   ├── repository/
│   │   └── MistakeRepository.java
│   ├── service/
│   │   └── MistakeService.java
│   ├── util/
│   │   └── InputUtil.java
│   ├── Main.java
│   └── MistakeTest.java
│
├── .gitignore
└── README.md
```

## How to Run the Project

### Prerequisites

- Java JDK 24 or later
- Git (optional, for cloning)

### 1. Clone the Repository

```cmd
git clone https://github.com/dasarigenai/CodeMistake-Memory.git
```

### 2. Open the Project Folder

```cmd
cd CodeMistake-Memory
```

### 3. Compile the Project

```cmd
javac -d . src\model\Mistake.java src\repository\MistakeRepository.java src\service\MistakeService.java src\util\InputUtil.java src\Main.java
```

### 4. Run the Application

```cmd
java Main
```

**Note:** The application currently uses `data/mistakes.txt` for file-based storage. Run the application from the project root directory.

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
### Day 14 – Topic-wise Performance Analysis
- Count coding mistakes topic-wise.
- Identify topics with the most mistakes.
- Identify topics with the fewest mistakes.
- Display a topic-wise performance report.
- Handle empty mistake records.
### Day 15 – Mistake-Based Learning Insights

- Generate personalized learning insights from saved mistakes.
- Identify topics that need more practice.
- Analyze mistakes based on difficulty level.
- Detect repeated mistakes for revision.
- Provide personalized learning suggestions.
- Recommend areas for regular revision.
For detailed daily updates, see [DAILY_PROGRESS.md](docs/DAILY_PROGRESS.md).

## Upcoming Development
- MySQL integration using JDBC
- Backend development using Spring Boot
- Frontend development
- Smart analytics and AI-based error explanations

## Future Enhancements

- Personal coding progress dashboard.
- AI-assisted error explanations.

## Project Goal

The goal of CodeMistake Memory is to help students and beginner developers convert their coding mistakes into learning opportunities.

**Learn from Errors. Improve with Every Attempt.**