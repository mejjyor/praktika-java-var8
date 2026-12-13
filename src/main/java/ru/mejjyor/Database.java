package ru.mejjyor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    private static final String URL = "jdbc:sqlite:games.db";

    public static Connection connect() throws SQLException {
        Connection connection = DriverManager.getConnection(URL);

        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
        }

        return connection;
    }

    public static void createTables(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {

            statement.execute("""
                CREATE TABLE IF NOT EXISTS platforms 
                (
                    id INTEGER PRIMARY KEY,
                    name TEXT NOT NULL UNIQUE
                )
                """);

            statement.execute("""
                CREATE TABLE IF NOT EXISTS genres 
                (
                    id INTEGER PRIMARY KEY,
                    name TEXT NOT NULL UNIQUE
                )
                """);

            statement.execute("""
                CREATE TABLE IF NOT EXISTS publishers 
                (
                    id INTEGER PRIMARY KEY,
                    name TEXT NOT NULL UNIQUE
                )
                """);

            statement.execute("""
                CREATE TABLE IF NOT EXISTS games 
                (
                    rank INTEGER PRIMARY KEY,
                    name TEXT NOT NULL,
                    platform_id INTEGER NOT NULL,
                    year INTEGER,
                    genre_id INTEGER NOT NULL,
                    publisher_id INTEGER,
                    na_sales REAL NOT NULL,
                    eu_sales REAL NOT NULL,
                    jp_sales REAL NOT NULL,
                    other_sales REAL NOT NULL,
                    global_sales REAL NOT NULL,

                    FOREIGN KEY (platform_id) REFERENCES platforms(id),
                    FOREIGN KEY (genre_id) REFERENCES genres(id),
                    FOREIGN KEY (publisher_id) REFERENCES publishers(id)
                )
                """);
        }
    }
}