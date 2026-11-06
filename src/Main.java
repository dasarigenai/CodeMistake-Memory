

import util.InputUtil;
import service.MistakeService;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        int choice;

        MistakeService service = new MistakeService();

        do {
            System.out.println("\n========== CodeMistake Memory ==========");
            System.out.println("1. Add a Coding Mistake");
            System.out.println("2. View All Mistakes");
            System.out.println("3. Search Mistakes");
            System.out.println("4. View Statistics");
            System.out.println("5. Review My Mistakes");
            System.out.println("0. Exit");

            choice = InputUtil.readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addMistake(service);
                    break;

                case 2:
                    System.out.println("View All Mistakes - Coming Soon!");
                    break;

                case 3:
                    System.out.println("Search Mistakes - Coming Soon!");
                    break;

                case 4:
                    System.out.println("Statistics - Coming Soon!");
                    break;

                case 5:
                    System.out.println("Review Mistakes - Coming Soon!");
                    break;

                case 0:
                    System.out.println(
                        "Thank you for using CodeMistake Memory!"
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid choice! Please select 0 to 5."
                    );
            }

        } while (choice != 0);
    }

    public static void addMistake(MistakeService service) {

        System.out.println("\n===== Add New Coding Mistake =====");

        String language =
            InputUtil.readString("Programming Language: ");

        String topic =
            InputUtil.readString("Topic: ");

        String errorType =
            InputUtil.readString("Error Type: ");

        String errorMessage =
            InputUtil.readString("Error Message: ");

        String incorrectCode =
            InputUtil.readString("Incorrect Code: ");

        String cause =
            InputUtil.readString("Cause of Error: ");

        String correctCode =
            InputUtil.readString("Corrected Code: ");

        String solution =
            InputUtil.readString("Solution: ");

        String difficulty =
            InputUtil.readString("Difficulty (Easy/Medium/Hard): ");

        String tags =
            InputUtil.readString("Tags: ");

        try {
            service.addMistake(
                language, topic, errorType,
                errorMessage, incorrectCode, cause,
                correctCode, solution, difficulty, tags
            );

        } catch (IOException e) {
            System.out.println("Error saving mistake: " + e.getMessage());
        }
    }
}
