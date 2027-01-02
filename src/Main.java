
import database.DatabaseConnection;
import java.sql.Connection;
import java.util.Map;
import util.InputUtil;
import service.MistakeService;
import java.sql.SQLException;
import model.Mistake;
import java.util.List;
public class Main {
public static void viewStatistics(MistakeService service) {

    System.out.println("\n========== Coding Mistake Statistics ==========");

    try {
        int total = service.getTotalMistakes();

        System.out.println("Total Mistakes: " + total);

        if (total == 0) {
            System.out.println("No statistics available!");
            return;
        }

        System.out.println("\nMistakes by Programming Language:");

        Map<String, Integer> languageCount =
            service.getMistakesByLanguage();

        for (Map.Entry<String, Integer> entry : languageCount.entrySet()) {
            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }

        System.out.println(
            "\nMost Common Language: " +
            service.getMostCommonLanguage()
        );

    } catch (SQLException e) {
        System.out.println("Error displaying statistics: " + e.getMessage());
    }
}
    public static void main(String[] args) {

    int choice;

    try (Connection connection = DatabaseConnection.getConnection()) {
        System.out.println("Database connected successfully!");
    } catch (SQLException e) {
        System.out.println("Database connection failed!");
        System.out.println(
            "Please check MySQL server and DB_URL, DB_USER, DB_PASSWORD settings."
        );
        return;
    }

    MistakeService service = new MistakeService();

        do {
            System.out.println("\n========== CodeMistake Memory ==========");
            System.out.println("1. Add a Coding Mistake");
            System.out.println("2. View All Mistakes");
            System.out.println("3. Search Mistakes");
            System.out.println("4. View Statistics");
            System.out.println("5. Review My Mistakes");
            System.out.println("6. Delete a Coding Mistake");
            System.out.println("7. Filter Mistakes");
            System.out.println("8. Smart Revision Recommendations");
            System.out.println("9. Repeated Mistake Detection");
            System.out.println("10. Mistake Severity Analysis");
            System.out.println("11. Topic-wise Performance Analysis");
            System.out.println("12. Mistake-Based Learning Insights");
            System.out.println("13. Update a Coding Mistake");
            System.out.println("0. Exit");

            choice = InputUtil.readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addMistake(service);
                    break;

                case 2:
    viewAllMistakes(service);
    break;
                

                case 3:
                    searchMistakes(service);
                    break;

                case 4:
                    viewStatistics(service);
                    break;

                case 5:
    reviewMistakes(service);
    break;
                case 6:
                    deleteMistake(service);
                    break;
                case 7:
    filterMistakes(service);
    break;
                case 8:
                    showRevisionRecommendations(service);
                    break;
                case 9:
    showRepeatedMistakes(service);
    break;

                case 10:
    showMistakeSeverityAnalysis(service);
    break;
                case 11:
    showTopicWisePerformance(service);
    break;
                case 12:
    showLearningInsights(service);
    break;
                case 13:
    updateMistake(service);
    break;
                case 0:
                    System.out.println(
                        "Thank you for using CodeMistake Memory!"
                    );
                    break;
                default:
                    System.out.println(
                        "Invalid choice! Please select 0 to 13."
                    );
            }

        } while (choice != 0);
    }

    public static void addMistake(MistakeService service) {

    System.out.println("\n===== Add New Coding Mistake =====");

    String language =
        InputUtil.readRequiredString("Programming Language: ");

    String topic =
        InputUtil.readRequiredString("Topic: ");

    String errorType =
        InputUtil.readRequiredString("Error Type: ");

    String errorMessage =
        InputUtil.readRequiredString("Error Message: ");

    String incorrectCode =
        InputUtil.readRequiredString("Incorrect Code: ");

    String cause =
        InputUtil.readRequiredString("Cause of Error: ");

    String correctCode =
        InputUtil.readRequiredString("Corrected Code: ");

    String solution =
        InputUtil.readRequiredString("Solution: ");

    String difficulty =
        InputUtil.readRequiredString("Difficulty (Easy/Medium/Hard): ");

    String tags =
        InputUtil.readRequiredString("Tags: ");

    try {
        service.addMistake(
            language, topic, errorType,
            errorMessage, incorrectCode, cause,
            correctCode, solution, difficulty, tags
        );

    } catch (SQLException e) {
        System.out.println("Error saving mistake: " + e.getMessage());
    }
}
public static void viewAllMistakes(MistakeService service) {

    System.out.println("\n========== All Coding Mistakes ==========");

    try {
        List<Mistake> mistakes = service.getAllMistakes();

        if (mistakes.isEmpty()) {
            System.out.println("No mistakes found!");
            return;
        }

        for (Mistake mistake : mistakes) {

            System.out.println("\n----------------------------------");
            System.out.println("Mistake ID: " + mistake.getId());
            System.out.println("Language: " + mistake.getLanguage());
            System.out.println("Topic: " + mistake.getTopic());
            System.out.println("Error Type: " + mistake.getErrorType());
            System.out.println("Error Message: " + mistake.getErrorMessage());
            System.out.println("Incorrect Code: " + mistake.getIncorrectCode());
            System.out.println("Cause: " + mistake.getCause());
            System.out.println("Correct Code: " + mistake.getCorrectCode());
            System.out.println("Solution: " + mistake.getSolution());
            System.out.println("Difficulty: " + mistake.getDifficulty());
            System.out.println("Tags: " + mistake.getTags());
            System.out.println("Date: " + mistake.getDate());
        }

        System.out.println("\nTotal Mistakes: " + mistakes.size());

    } catch (SQLException e) {
        System.out.println("Error reading mistakes: " + e.getMessage());
    }
}

public static void reviewMistakes(MistakeService service) {

    System.out.println("\n========== Self Review Mode ==========");

    try {
        List<Mistake> mistakes = service.getAllMistakes();

        if (mistakes.isEmpty()) {
            System.out.println("No mistakes available to review!");
            return;
        }

        int index = 0;

        while (true) {

            Mistake mistake = mistakes.get(index);

            System.out.println("\n----------------------------------");
            System.out.println("Review " + (index + 1) + " of " + mistakes.size());
            System.out.println("Mistake ID: " + mistake.getId());
            System.out.println("Language: " + mistake.getLanguage());
            System.out.println("Topic: " + mistake.getTopic());
            System.out.println("Error Type: " + mistake.getErrorType());
            System.out.println("Error Message: " + mistake.getErrorMessage());
            System.out.println("Incorrect Code: " + mistake.getIncorrectCode());

            System.out.println("\nThink about how to correct this mistake.");

            System.out.println("\n1. Reveal Correct Solution");
            System.out.println("2. Next Mistake");
            System.out.println("3. Previous Mistake");
            System.out.println("0. Exit Review");

            int choice = InputUtil.readInt("Enter your choice: ");

            if (choice == 1) {

                System.out.println("\n===== Correct Solution =====");
                System.out.println("Correct Code: " + mistake.getCorrectCode());
                System.out.println("Solution: " + mistake.getSolution());

            } else if (choice == 2) {

                if (index < mistakes.size() - 1) {
                    index++;
                } else {
                    System.out.println("You have reached the last mistake!");
                }

            } else if (choice == 3) {

                if (index > 0) {
                    index--;
                } else {
                    System.out.println("This is the first mistake!");
                }

            } else if (choice == 0) {

                System.out.println("Self Review completed!");
                break;

            } else {
                System.out.println("Invalid choice!");
            }
        }

    } catch (SQLException e) {
        System.out.println("Error reviewing mistakes: " + e.getMessage());
    }
}

    public static void searchMistakes(MistakeService service) {
        String keyword = InputUtil.readString("Enter keyword (Language / Topic / Error Type): ");

        try {
            List<Mistake> results = service.searchMistakes(keyword);

            if (results.isEmpty()) {
                System.out.println("No matching mistakes found.");
                return;
            }

            System.out.println("\n===== Search Results =====");
            for (Mistake mistake : results) {
                System.out.println("ID: " + mistake.getId()
                    + " | Language: " + mistake.getLanguage()
                    + " | Topic: " + mistake.getTopic()
                    + " | Error Type: " + mistake.getErrorType());
            }
            System.out.println("Total matching mistakes: " + results.size());
        } catch (SQLException e) {
            System.out.println("Error searching mistakes: " + e.getMessage());
        }
    }
    public static void filterMistakes(MistakeService service) {

    System.out.println("\n========== Filter Mistakes ==========");

    String language = InputUtil.readString(
        "Enter Language (leave empty to skip): ");

    String topic = InputUtil.readString(
        "Enter Topic (leave empty to skip): ");

    String difficulty = InputUtil.readString(
        "Enter Difficulty (Easy/Medium/Hard, leave empty to skip): ");

    try {
        List<Mistake> results =
            service.filterMistakes(language, topic, difficulty);

        if (results.isEmpty()) {
            System.out.println("No matching mistakes found!");
            return;
        }

        for (Mistake mistake : results) {
            System.out.println(
                "ID: " + mistake.getId()
                + " | Language: " + mistake.getLanguage()
                + " | Topic: " + mistake.getTopic()
                + " | Difficulty: " + mistake.getDifficulty()
            );
        }

        System.out.println("Total matching mistakes: " + results.size());

    } catch (SQLException e) {
        System.out.println("Error filtering mistakes: " + e.getMessage());
    }
}
        public static void deleteMistake(MistakeService service) {

        System.out.println("\n===== Delete Coding Mistake =====");

        try {
            List<Mistake> mistakes = service.getAllMistakes();

            if (mistakes.isEmpty()) {
                System.out.println("No mistakes available to delete!");
                return;
            }

            for (Mistake mistake : mistakes) {
                System.out.println(
                    "ID: " + mistake.getId()
                    + " | Language: " + mistake.getLanguage()
                    + " | Topic: " + mistake.getTopic()
                );
            }

           int id = InputUtil.readPositiveInt("Enter Mistake ID to delete: ");

            boolean deleted = service.deleteMistake(id);

            if (deleted) {
                System.out.println("Mistake deleted successfully!");
            } else {
                System.out.println("Mistake ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting mistake: " + e.getMessage());
        }
    }
    public static void showRevisionRecommendations(MistakeService service) {

    System.out.println("\n========== Smart Revision Recommendations ==========");

    try {
        List<Mistake> recommendations =
            service.getRevisionRecommendations();

        if (recommendations.isEmpty()) {
            System.out.println("No mistakes available for revision!");
            return;
        }

        int count = 1;

        for (Mistake mistake : recommendations) {

            String priority = "Low";

            if (mistake.getDifficulty().equalsIgnoreCase("Hard")) {
                priority = "High";
            } else if (mistake.getDifficulty().equalsIgnoreCase("Medium")) {
                priority = "Medium";
            }

            System.out.println("\nPriority " + count);
            System.out.println("Mistake ID: " + mistake.getId());
            System.out.println("Language: " + mistake.getLanguage());
            System.out.println("Topic: " + mistake.getTopic());
            System.out.println("Difficulty: " + mistake.getDifficulty());
            System.out.println("Revision Priority: " + priority);

            count++;
        }

    } catch (SQLException e) {
        System.out.println("Error generating recommendations: " + e.getMessage());
    }
}
public static void showRepeatedMistakes(MistakeService service) {

    System.out.println("\n========== Repeated Mistake Detection ==========");

    try {

        Map<String, Integer> repeatedMistakes =
            service.getRepeatedMistakes();

        if (repeatedMistakes.isEmpty()) {
            System.out.println("No repeated mistakes found!");
            return;
        }

        System.out.println("\nRepeated Mistakes:");

        for (Map.Entry<String, Integer> entry :
                repeatedMistakes.entrySet()) {

            System.out.println("\nMistake Pattern: " + entry.getKey());
            System.out.println("Occurrences: " + entry.getValue());
        }

        System.out.println("\nTotal Repeated Patterns: "
                + repeatedMistakes.size());

    } catch (SQLException e) {
        System.out.println("Error detecting repeated mistakes: "
                + e.getMessage());
    }
}
public static void showMistakeSeverityAnalysis(MistakeService service) {

    System.out.println("\n========== Mistake Severity Analysis ==========");

    try {

        Map<String, Integer> difficultyCount =
            service.getMistakesByDifficulty();

        if (difficultyCount.isEmpty()) {
            System.out.println("No mistakes available for analysis!");
            return;
        }

        int total = service.getTotalMistakes();

        System.out.println("\nDifficulty-wise Analysis:");

        for (Map.Entry<String, Integer> entry :
                difficultyCount.entrySet()) {

            double percentage =
                (entry.getValue() * 100.0) / total;

            System.out.printf(
                "%s : %d (%.2f%%)%n",
                entry.getKey(),
                entry.getValue(),
                percentage
            );
        }

        int maxCount = 0;

for (Map.Entry<String, Integer> entry :
        difficultyCount.entrySet()) {

    if (entry.getValue() > maxCount) {
        maxCount = entry.getValue();
    }
}

System.out.print("\nMost Common Difficulty: ");

boolean first = true;

for (Map.Entry<String, Integer> entry :
        difficultyCount.entrySet()) {

    if (entry.getValue() == maxCount) {

        if (!first) {
            System.out.print(", ");
        }

        System.out.print(entry.getKey());
        first = false;
    }
}

System.out.println(" (" + maxCount + " mistakes)");

    } catch (SQLException e) {
        System.out.println("Error analyzing mistake severity: "
                + e.getMessage());
    }
}
public static void showTopicWisePerformance(MistakeService service) {

    System.out.println("\n========== Topic-wise Performance Analysis ==========");

    try {

        Map<String, Integer> topicCount =
            service.getMistakesByTopic();

        if (topicCount.isEmpty()) {
            System.out.println("No mistakes available for topic-wise analysis!");
            return;
        }

        System.out.println("\nTopic-wise Mistake Count:");

        for (Map.Entry<String, Integer> entry :
                topicCount.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }

        int maxCount = 0;
        int minCount = Integer.MAX_VALUE;

        for (int count : topicCount.values()) {
            maxCount = Math.max(maxCount, count);
            minCount = Math.min(minCount, count);
        }

        System.out.print("\nTopics with Most Mistakes: ");

        boolean first = true;

        for (Map.Entry<String, Integer> entry :
                topicCount.entrySet()) {

            if (entry.getValue() == maxCount) {
                if (!first) System.out.print(", ");
                System.out.print(entry.getKey());
                first = false;
            }
        }

        System.out.println(" (" + maxCount + " mistakes)");

        System.out.print("Topics with Fewest Mistakes: ");

        first = true;

        for (Map.Entry<String, Integer> entry :
                topicCount.entrySet()) {

            if (entry.getValue() == minCount) {
                if (!first) System.out.print(", ");
                System.out.print(entry.getKey());
                first = false;
            }
        }

        System.out.println(" (" + minCount + " mistakes)");

    } catch (SQLException e) {
        System.out.println("Error analyzing topic performance: "
                + e.getMessage());
    }
}

public static void showLearningInsights(MistakeService service) {

    System.out.println("\n========== Mistake-Based Learning Insights ==========");

    try {

        List<Mistake> mistakes = service.getAllMistakes();

        if (mistakes.isEmpty()) {
            System.out.println("No mistakes available to generate learning insights!");
            return;
        }

        Map<String, Integer> topicCount = service.getMistakesByTopic();
        Map<String, Integer> difficultyCount = service.getMistakesByDifficulty();
        Map<String, Integer> repeatedMistakes = service.getRepeatedMistakes();

        System.out.println("\nTotal Mistakes: " + mistakes.size());

        System.out.println("\nTopics Needing Attention:");

        int maxCount = 0;

        for (int count : topicCount.values()) {
            maxCount = Math.max(maxCount, count);
        }

        for (Map.Entry<String, Integer> entry : topicCount.entrySet()) {
            if (entry.getValue() == maxCount) {
                System.out.println("- Focus on " + entry.getKey()
                        + " (" + entry.getValue() + " mistakes)");
            }
        }

        System.out.println("\nDifficulty Analysis:");

        for (Map.Entry<String, Integer> entry : difficultyCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("\nPersonalized Learning Suggestions:");

        if (maxCount > 1) {
            System.out.println("1. Practise the topic with the most mistakes regularly.");
        } else {
            System.out.println("1. Continue practising all topics consistently.");
        }

       boolean hasHardMistakes = false;

for (Map.Entry<String, Integer> entry : difficultyCount.entrySet()) {
    if ("Hard".equalsIgnoreCase(entry.getKey())
            && entry.getValue() > 0) {
        hasHardMistakes = true;
        break;
    }
}

if (hasHardMistakes) {
    System.out.println("2. Give extra attention to Hard-level coding problems.");
} else {
    System.out.println("2. Gradually practise more challenging problems.");
}

        if (!repeatedMistakes.isEmpty()) {
            System.out.println("3. Review repeated mistakes and understand their causes.");
        } else {
            System.out.println("3. Continue reviewing mistakes to avoid repeating them.");
        }

        System.out.println("4. Revise incorrect code and practise writing the correct solution.");

    } catch (SQLException e) {
        System.out.println("Error generating learning insights: " + e.getMessage());
    }
}
public static void updateMistake(MistakeService service) {

    System.out.println("\n===== Update Coding Mistake =====");

    try {

        List<Mistake> mistakes = service.getAllMistakes();

        if (mistakes.isEmpty()) {
            System.out.println("No mistakes available to update!");
            return;
        }

        for (Mistake mistake : mistakes) {
            System.out.println(
                "ID: " + mistake.getId()
                + " | Language: " + mistake.getLanguage()
                + " | Topic: " + mistake.getTopic()
            );
        }

        int id = InputUtil.readPositiveInt("Enter Mistake ID to update: ");

        Mistake existing = service.getMistakeById(id);

        if (existing == null) {
            System.out.println("Mistake ID not found!");
            return;
        }

        System.out.println("\nEnter Updated Details:");

        String language = InputUtil.readRequiredString("Programming Language: ");
        String topic = InputUtil.readRequiredString("Topic: ");
        String errorType = InputUtil.readRequiredString("Error Type: ");
        String errorMessage = InputUtil.readRequiredString("Error Message: ");
        String incorrectCode = InputUtil.readRequiredString("Incorrect Code: ");
        String cause = InputUtil.readRequiredString("Cause of Error: ");
        String correctCode = InputUtil.readRequiredString("Corrected Code: ");
        String solution = InputUtil.readRequiredString("Solution: ");
        String difficulty = InputUtil.readRequiredString("Difficulty (Easy/Medium/Hard): ");
        String tags = InputUtil.readRequiredString("Tags: ");

        Mistake updated = new Mistake(
            id, language, topic, errorType,
            errorMessage, incorrectCode, cause,
            correctCode, solution, difficulty,
            tags, existing.getDate()
        );

        boolean success = service.updateMistake(updated);

        if (success) {
            System.out.println("Mistake updated successfully!");
        } else {
            System.out.println("Mistake update failed!");
        }

    } catch (SQLException e) {
        System.out.println("Error updating mistake: " + e.getMessage());
    }
}

}
