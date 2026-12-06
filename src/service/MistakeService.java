
package service;

import model.Mistake;
import repository.MistakeRepository;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class MistakeService {

    private MistakeRepository repository;

    public MistakeService() {
        repository = new MistakeRepository();
    }

    public void addMistake(
            String language,
            String topic,
            String errorType,
            String errorMessage,
            String incorrectCode,
            String cause,
            String correctCode,
            String solution,
            String difficulty,
            String tags) throws IOException {

        int id = repository.getNextId();

        String date = LocalDate.now().toString();

        Mistake mistake = new Mistake(
            id, language, topic, errorType,
            errorMessage, incorrectCode, cause,
            correctCode, solution, difficulty,
            tags, date
        );

        repository.saveMistake(mistake);

        System.out.println("\nMistake added successfully!");
        System.out.println("Mistake ID: " + id);
    }
public List<Mistake> getAllMistakes() throws IOException {
    return repository.getAllMistakes();
}

    public List<Mistake> searchMistakes(String keyword) throws IOException {
        List<Mistake> results = new java.util.ArrayList<>();
        String key = keyword.trim().toLowerCase();

        if (key.isEmpty()) {
            return results;
        }

        for (Mistake mistake : repository.getAllMistakes()) {
            String language = mistake.getLanguage() == null ? "" : mistake.getLanguage().toLowerCase();
            String topic = mistake.getTopic() == null ? "" : mistake.getTopic().toLowerCase();
            String errorType = mistake.getErrorType() == null ? "" : mistake.getErrorType().toLowerCase();

            if (language.contains(key) || topic.contains(key) || errorType.contains(key)) {
                results.add(mistake);
            }
        }

        return results;
    }
        public boolean deleteMistake(int id) throws IOException {
        return repository.deleteMistake(id);
    }
}
