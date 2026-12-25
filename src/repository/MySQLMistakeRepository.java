package repository;

import database.DatabaseConnection;
import model.Mistake;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MySQLMistakeRepository {

    public void saveMistake(Mistake mistake) throws SQLException {

        String sql = "INSERT INTO mistakes VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, mistake.getId());
            statement.setString(2, mistake.getLanguage());
            statement.setString(3, mistake.getTopic());
            statement.setString(4, mistake.getErrorType());
            statement.setString(5, mistake.getErrorMessage());
            statement.setString(6, mistake.getIncorrectCode());
            statement.setString(7, mistake.getCause());
            statement.setString(8, mistake.getCorrectCode());
            statement.setString(9, mistake.getSolution());
            statement.setString(10, mistake.getDifficulty());
            statement.setString(11, mistake.getTags());
            statement.setString(12, mistake.getDate());

            statement.executeUpdate();
        }
    }

    public List<Mistake> getAllMistakes() throws SQLException {

        List<Mistake> mistakes = new ArrayList<>();

        String sql = "SELECT * FROM mistakes ORDER BY id";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                Mistake mistake = new Mistake(
                    result.getInt("id"),
                    result.getString("language"),
                    result.getString("topic"),
                    result.getString("error_type"),
                    result.getString("error_message"),
                    result.getString("incorrect_code"),
                    result.getString("cause"),
                    result.getString("correct_code"),
                    result.getString("solution"),
                    result.getString("difficulty"),
                    result.getString("tags"),
                    result.getString("mistake_date")
                );

                mistakes.add(mistake);
            }
        }

        return mistakes;
    }

    public boolean deleteMistake(int id) throws SQLException {

        String sql = "DELETE FROM mistakes WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;
        }
    }
    public int getNextId() throws SQLException {

    String sql = "SELECT COALESCE(MAX(id), 0) + 1 AS next_id FROM mistakes";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql);
         ResultSet result = statement.executeQuery()) {

        if (result.next()) {
            return result.getInt("next_id");
        }
    }

    return 1;
}
}