
package repository;
import java.io.BufferedReader;
import java.io.FileReader;
import model.Mistake;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class MistakeRepository {

    private static final String FILE_PATH = "data/mistakes.txt";

    public void saveMistake(Mistake mistake) throws IOException {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(FILE_PATH, true))) {

            writer.write(
                mistake.getId() + "|" +
                clean(mistake.getLanguage()) + "|" +
                clean(mistake.getTopic()) + "|" +
                clean(mistake.getErrorType()) + "|" +
                clean(mistake.getErrorMessage()) + "|" +
                clean(mistake.getIncorrectCode()) + "|" +
                clean(mistake.getCause()) + "|" +
                clean(mistake.getCorrectCode()) + "|" +
                clean(mistake.getSolution()) + "|" +
                clean(mistake.getDifficulty()) + "|" +
                clean(mistake.getTags()) + "|" +
                clean(mistake.getDate())
            );

            writer.newLine();
        }
    }

    private String clean(String value) {
        if (value == null) {
            return "";
        }

        return value.replace("|", "/")
                    .replace("\n", " ")
                    .replace("\r", " ");   
 }
public int getNextId() throws IOException {

    int maxId = 0;

    try (BufferedReader reader =
            new BufferedReader(new FileReader(FILE_PATH))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] parts = line.split("\\|", -1);

            if (parts.length > 0) {
                int id = Integer.parseInt(parts[0]);

                if (id > maxId) {
                    maxId = id;
                }
            }
        }

    } catch (java.io.FileNotFoundException e) {
        return 1;
    }

    return maxId + 1;
}
}
