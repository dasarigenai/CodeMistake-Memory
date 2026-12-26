
package service;
import java.util.Map;
import java.util.HashMap;
import model.Mistake;
import repository.MySQLMistakeRepository;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class MistakeService {

    private MySQLMistakeRepository repository;

    public MistakeService() {
    repository = new MySQLMistakeRepository();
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
            String tags) throws SQLException {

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
public List<Mistake> getAllMistakes() throws SQLException {
    return repository.getAllMistakes();
}
public int getTotalMistakes() throws SQLException {
    return repository.getAllMistakes().size();
}
public Map<String, Integer> getMistakesByLanguage() throws SQLException {

    Map<String, Integer> languageCount = new HashMap<>();

    for (Mistake mistake : repository.getAllMistakes()) {

        String language = mistake.getLanguage();

        languageCount.put(
            language,
            languageCount.getOrDefault(language, 0) + 1
        );
    }

    return languageCount;
}
public String getMostCommonLanguage() throws SQLException {

    Map<String, Integer> languageCount = getMistakesByLanguage();

    String mostCommon = "No mistakes found";
    int maxCount = 0;

    for (Map.Entry<String, Integer> entry : languageCount.entrySet()) {

        if (entry.getValue() > maxCount) {
            maxCount = entry.getValue();
            mostCommon = entry.getKey();
        }
    }

    return mostCommon;
}


    public List<Mistake> searchMistakes(String keyword) throws SQLException {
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
    public List<Mistake> filterMistakes(
        String language,
        String topic,
        String difficulty) throws SQLException {

    List<Mistake> results = new java.util.ArrayList<>();

    for (Mistake mistake : repository.getAllMistakes()) {

        boolean languageMatch = language.isEmpty()
            || mistake.getLanguage().equalsIgnoreCase(language);

        boolean topicMatch = topic.isEmpty()
            || mistake.getTopic().equalsIgnoreCase(topic);

        boolean difficultyMatch = difficulty.isEmpty()
            || mistake.getDifficulty().equalsIgnoreCase(difficulty);

        if (languageMatch && topicMatch && difficultyMatch) {
            results.add(mistake);
        }
    }

    return results;
}
public List<Mistake> getRevisionRecommendations() throws SQLException {

    List<Mistake> recommendations = new java.util.ArrayList<>(
        repository.getAllMistakes()
    );

    recommendations.sort((m1, m2) -> {

        int priority1 = getDifficultyPriority(m1.getDifficulty());
        int priority2 = getDifficultyPriority(m2.getDifficulty());

        return Integer.compare(priority1, priority2);
    });

    return recommendations;
}

private int getDifficultyPriority(String difficulty) {

    if (difficulty == null) {
        return 4;
    }

    switch (difficulty.toLowerCase()) {
        case "hard":
            return 1;

        case "medium":
            return 2;

        case "easy":
            return 3;

        default:
            return 4;
    }
}
    public Map<String, Integer> getRepeatedMistakes() throws SQLException {

    Map<String, Integer> mistakeCount = new HashMap<>();

    List<Mistake> mistakes = repository.getAllMistakes();

    for (Mistake mistake : mistakes) {

        String key = mistake.getLanguage() + " | "
                   + mistake.getTopic() + " | "
                   + mistake.getErrorType();

        mistakeCount.put(
            key,
            mistakeCount.getOrDefault(key, 0) + 1
        );
    }

    Map<String, Integer> repeatedMistakes = new HashMap<>();

    for (Map.Entry<String, Integer> entry : mistakeCount.entrySet()) {

        if (entry.getValue() > 1) {
            repeatedMistakes.put(entry.getKey(), entry.getValue());
        }
    }

    return repeatedMistakes;
}
public boolean updateMistake(Mistake mistake) throws SQLException {
    return repository.updateMistake(mistake);
}
public Mistake getMistakeById(int id) throws SQLException {
    return repository.getMistakeById(id);
}

        public boolean deleteMistake(int id) throws SQLException {
        return repository.deleteMistake(id);
    }
    public Map<String, Integer> getMistakesByDifficulty() throws SQLException {

    Map<String, Integer> difficultyCount = new HashMap<>();

    for (Mistake mistake : repository.getAllMistakes()) {

        String difficulty = mistake.getDifficulty();

        difficultyCount.put(
            difficulty,
            difficultyCount.getOrDefault(difficulty, 0) + 1
        );
    }

    return difficultyCount;
}
public Map<String, Integer> getMistakesByTopic() throws SQLException {

    Map<String, Integer> topicCount = new HashMap<>();

    for (Mistake mistake : repository.getAllMistakes()) {

        String topic = mistake.getTopic();

        topicCount.put(
            topic,
            topicCount.getOrDefault(topic, 0) + 1
        );
    }

    return topicCount;
}
}
