package ru.mejjyor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class GameRepository {

    private final Connection connection;

    public GameRepository(Connection connection) {
        this.connection = connection;
    }

    private int getOrCreateId(String table, String name)
            throws SQLException {

        String insertSql = "INSERT OR IGNORE INTO " + table + " (name) VALUES (?)";

        try (PreparedStatement statement = connection.prepareStatement(insertSql)) {
            statement.setString(1, name);
            statement.executeUpdate();
        }

        String selectSql = "SELECT id FROM " + table + " WHERE name = ?";
        try (PreparedStatement statement = connection.prepareStatement(selectSql)) {
            statement.setString(1, name);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return result.getInt("id");
                }
            }
        }

        throw new SQLException("не удалось получить id: " + name);
    }

    public void saveAll(List<Game> games) throws SQLException {

        String sql = """
                INSERT INTO games 
                (
                    rank, name, platform_id, year, genre_id,
                    publisher_id, na_sales, eu_sales,
                    jp_sales, other_sales, global_sales
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                ON CONFLICT(rank) DO NOTHING
                """;

        connection.setAutoCommit(false);

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            for (Game game : games) {

                int platformId = getOrCreateId("platforms", game.getPlatform());
                int genreId = getOrCreateId("genres", game.getGenre());
                Integer publisherId = null;

                if (!"N/A".equals(game.getPublisher()) && game.getPublisher() != null) {
                    publisherId = getOrCreateId("publishers", game.getPublisher());
                }

                statement.setInt(1, game.getRank());
                statement.setString(2, game.getName());
                statement.setInt(3, platformId);
                statement.setObject(4, game.getYear());
                statement.setInt(5, genreId);
                statement.setObject(6, publisherId);
                statement.setDouble(7, game.getNaSales());
                statement.setDouble(8, game.getEuSales());
                statement.setDouble(9, game.getJpSales());
                statement.setDouble(10, game.getOtherSales());
                statement.setDouble(11, game.getGlobalSales());
                statement.addBatch();

            }
            statement.executeBatch();
            connection.commit();
        } 
        
        catch (SQLException e) {
            connection.rollback();
            throw e;
        } 
        
        finally {
            connection.setAutoCommit(true);
        }
    }

    public int countGames() throws SQLException {

        String sql = "SELECT COUNT(*) FROM games";

        try (PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {
            result.next();
            return result.getInt(1);
        }
    }
}