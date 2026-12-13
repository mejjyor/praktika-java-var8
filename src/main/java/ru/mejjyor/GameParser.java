package ru.mejjyor;

import com.opencsv.CSVReader;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class GameParser {

    public List<Game> parse() throws Exception 
    
    {
        List<Game> games = new ArrayList<>();
        InputStream input = getClass().getResourceAsStream("/Игры.csv");

        if (input == null) {
            throw new IllegalStateException("файл игры.csv не найден");
        }

        try (CSVReader reader = new CSVReader(
                new InputStreamReader(input, StandardCharsets.UTF_8))) {

            reader.readNext();

            String[] row;

            while ((row = reader.readNext()) != null) {
                Game game = new Game(
                        Integer.parseInt(row[0]), row[1], row[2], row[3].equals("N/A") ? null : Integer.parseInt(row[3]),
                        row[4], row[5], Double.parseDouble(row[6]), Double.parseDouble(row[7]), Double.parseDouble(row[8]),
                        Double.parseDouble(row[9]), Double.parseDouble(row[10])
                );

                games.add(game);
            }
        }
        
        return games;
    }
}