
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static String getRequiredVariable(String name)
            throws SQLException {

        String value = System.getenv(name);

        if (value == null || value.isBlank()) {
            throw new SQLException(
                    name + " environment variable is not set."
            );
        }

        return value;
    }

    public static Connection getConnection() throws SQLException {

        String url = getRequiredVariable("DB_URL");
        String user = getRequiredVariable("DB_USER");
        String password = getRequiredVariable("DB_PASSWORD");

        return DriverManager.getConnection(url, user, password);
    }
}
