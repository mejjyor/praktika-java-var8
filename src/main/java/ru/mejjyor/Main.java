package ru.mejjyor;

import java.sql.Connection;
import java.util.List;
import java.util.Map;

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

            GameAnalytics analytics = new GameAnalytics(connection);

            System.out.println("\nзадание 1");
            System.out.println("средние глобальные продажи по платформам:");

            Map<String, Double> sales = analytics.getAverageSalesByPlatform();

            for (Map.Entry<String, Double> entry : sales.entrySet()) {
                System.out.printf("%-10s %.4f млн копий%n", entry.getKey(), entry.getValue());
            }

            GameChart.createChart(sales);
            System.out.println("диаграмма успешно сохранена!");

            System.out.println("\nзадание 2");
            System.out.println("лидер продаж в европе за 2000 год:");

            analytics.getBestGameInEurope();

            System.out.println("\nзадание 3");
            System.out.println("лидер продаж спортивных игр в японии за 2000–2006 годы:");

            analytics.getBestSportsGameInJapan();
        }
    }
}