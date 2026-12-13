package ru.mejjyor;

import java.sql.Connection;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        GameParser parser = new GameParser();
        List<Game> games = parser.parse();

        System.out.println("количество загруженных игр: " + games.size());
        
        System.out.println("первая игра:");
        System.out.println(games.getFirst());

        try (Connection connection = Database.connect()) {
            System.out.println("Подключение к базе данных успешно!");
            
            Database.createTables(connection);
            System.out.println("Таблицы успешно созданы!");
        }
    }
}