package ru.mejjyor;

import java.sql.Connection;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {
        GameParser parser = new GameParser();
        List<Game> games = parser.parse();

        System.out.println("количество загруженных игр: " + games.size());

        try (Connection connection = Database.connect()) {
            System.out.println("подключение к бд успешно!");

            Database.createTables(connection);
            System.out.println("таблицы успешно созданы!");

            GameRepository repository = new GameRepository(connection);
            repository.saveAll(games);

            System.out.println("данные успешно сохранены!");
            System.out.println("количество игр в бд: " + repository.countGames());
        }
    }
}