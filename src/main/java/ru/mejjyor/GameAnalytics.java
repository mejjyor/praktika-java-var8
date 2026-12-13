package ru.mejjyor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

public class GameAnalytics {
    private final Connection connection;
    
    public GameAnalytics(Connection connection) {
        this.connection = connection;
    }

    public Map<String, Double> getAverageSalesByPlatform()
            throws SQLException {

        Map<String, Double> sales = new LinkedHashMap<>();
        String sql = """
                SELECT p.name, AVG(g.global_sales) AS average_sales
                FROM games g
                JOIN platforms p ON g.platform_id = p.id
                GROUP BY p.id, p.name
                ORDER BY average_sales DESC
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                sales.put(result.getString("name"), result.getDouble("average_sales"));
            }
        }

        return sales;
    }

    public void getBestGameInEurope() throws SQLException {
        String sql = """
                SELECT name, eu_sales
                FROM games
                WHERE year = 2000
                ORDER BY eu_sales DESC, rank
                LIMIT 1
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {
            if (result.next()) {
                System.out.println("название игры: " + result.getString("name"));
                System.out.println("продажи в Европе: " + result.getDouble("eu_sales") + " млн копий");
            }
        }
    }

    public void getBestSportsGameInJapan() throws SQLException {

        String sql = """
                SELECT g.name, g.year, g.jp_sales
                FROM games g
                JOIN genres ge ON g.genre_id = ge.id
                WHERE g.year BETWEEN 2000 AND 2006
                AND ge.name = 'Sports'
                ORDER BY g.jp_sales DESC, g.rank
                LIMIT 1
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {
            if (result.next()) {
                System.out.println("название игры: " + result.getString("name"));
                System.out.println("год выпуска: " + result.getInt("year"));
                System.out.println("продажи в Японии: " + result.getDouble("jp_sales") + " млн копий");
            }
        }
    }
}