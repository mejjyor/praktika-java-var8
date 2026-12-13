package ru.mejjyor;

import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        GameParser parser = new GameParser();
        List<Game> games = parser.parse();

        System.out.println("количество загруженных игр: " + games.size());
        
        System.out.println("первая игра:");
        System.out.println(games.getFirst());

        System.out.println("последняя игра:");
        System.out.println(games.getLast());
    }
}