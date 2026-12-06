
package repository;
import java.io.BufferedReader;
import java.io.FileReader;
import model.Mistake;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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
public List<Mistake> getAllMistakes() throws IOException {

    List<Mistake> mistakes = new ArrayList<>();

    try (BufferedReader reader =
            new BufferedReader(new FileReader(FILE_PATH))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] parts = line.split("\\|", -1);

            if (parts.length != 12) {
                continue;
            }

            Mistake mistake = new Mistake(
                Integer.parseInt(parts[0]),
                parts[1],
                parts[2],
                parts[3],
                parts[4],
                parts[5],
                parts[6],
                parts[7],
                parts[8],
                parts[9],
                parts[10],
                parts[11]
            );

            mistakes.add(mistake);
        }

    } catch (java.io.FileNotFoundException e) {
        return mistakes;
    }

    return mistakes;
}
public boolean deleteMistake(int id) throws IOException {

    List<Mistake> mistakes = getAllMistakes();

    boolean found = false;

    try (BufferedWriter writer =
            new BufferedWriter(new FileWriter(FILE_PATH))) {

        for (Mistake mistake : mistakes) {

            if (mistake.getId() == id) {
                found = true;
                continue;
            }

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

    return found;
}
}
