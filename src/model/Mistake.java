
package model;

public class Mistake {

    private int id;
    private String language;
    private String topic;
    private String errorType;
    private String errorMessage;
    private String incorrectCode;
    private String cause;
    private String correctCode;
    private String solution;
    private String difficulty;
    private String tags;
    private String date;

    // Constructor
    public Mistake(int id, String language, String topic,
                   String errorType, String errorMessage,
                   String incorrectCode, String cause,
                   String correctCode, String solution,
                   String difficulty, String tags, String date) {

        this.id = id;
        this.language = language;
        this.topic = topic;
        this.errorType = errorType;
        this.errorMessage = errorMessage;
        this.incorrectCode = incorrectCode;
        this.cause = cause;
        this.correctCode = correctCode;
        this.solution = solution;
        this.difficulty = difficulty;
        this.tags = tags;
        this.date = date;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getLanguage() {
        return language;
    }

    public String getTopic() {
        return topic;
    }

    public String getErrorType() {
        return errorType;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public String getIncorrectCode() {
        return incorrectCode;
    }

    public String getCause() {
        return cause;
    }

    public String getCorrectCode() {
        return correctCode;
    }

    public String getSolution() {
        return solution;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public String getTags() {
        return tags;
    }

    public String getDate() {
        return date;
    }

    // Setters
    public void setLanguage(String language) {
        this.language = language;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public void setErrorType(String errorType) {
        this.errorType = errorType;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public void setIncorrectCode(String incorrectCode) {
        this.incorrectCode = incorrectCode;
    }

    public void setCause(String cause) {
        this.cause = cause;
    }

    public void setCorrectCode(String correctCode) {
        this.correctCode = correctCode;
    }

    public void setSolution(String solution) {
        this.solution = solution;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public void setDate(String date) {
        this.date = date;
    }
}

