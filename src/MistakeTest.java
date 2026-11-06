import model.Mistake;

public class MistakeTest {
    public static void main(String[] args) {

        Mistake mistake = new Mistake(
            1,
            "Java",
            "Arrays",
            "Logical",
            "Incorrect array result",
            "i <= arr.length",
            "The loop goes beyond the last valid index",
            "i < arr.length",
            "Use a less-than condition",
            "Easy",
            "arrays, loops",
            "2026-10-17"
        );

        System.out.println("Mistake ID: " + mistake.getId());
        System.out.println("Language: " + mistake.getLanguage());
        System.out.println("Topic: " + mistake.getTopic());
        System.out.println("Error Type: " + mistake.getErrorType());
        System.out.println("Correct Code: " + mistake.getCorrectCode());
    }
}