package ca.centennial.comp228.lab6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class Db {
    // Your MySQL credentials
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "Basem123";

    // Schema per Lab 6 name
    public static final String SCHEMA = "lab6_BasemAlBalkhi";

    // URL without schema (for creating schema)
    private static final String URL_SERVER = "jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    // URL with schema (for normal work)
    public static final String URL_SCHEMA = "jdbc:mysql://localhost:3306/" + SCHEMA + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    private Db() {}

    /** Ensure schema and table exist. Call once at startup. */
    public static void ensureReady() throws SQLException {
        try (Connection c = DriverManager.getConnection(URL_SERVER, DB_USERNAME, DB_PASSWORD);
             Statement st = c.createStatement()) {
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS " + SCHEMA);
        }

        try (Connection c = DriverManager.getConnection(URL_SCHEMA, DB_USERNAME, DB_PASSWORD);
             Statement st = c.createStatement()) {
            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS lotto_run (
                  id INT AUTO_INCREMENT PRIMARY KEY,
                  run_no INT NOT NULL,
                  numbers VARCHAR(255) NOT NULL,
                  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
            """);
        }
    }

    /** Get a connection to the Lab6 schema. Caller should close(). */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL_SCHEMA, DB_USERNAME, DB_PASSWORD);
    }
}
