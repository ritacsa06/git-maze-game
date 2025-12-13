package model.arena;

import model.entities.*;
import java.util.*;
import model.strategy.*;

public class ArenaFactory {

    //Preenche a arena

    public Arena createArena(char[][] map) {
        Arena arena = new Arena(map);

        for (int y = 0; y < map.length; y++) {
            for (int x = 0; x < map[y].length; x++) {
                char c = map[y][x];

                switch (c) {
                    case '@' -> {
                        arena.setHero(new Hero(new Position(x, y)));
                        map[y][x] = ' ';
                    }
                    case 'X' -> {
                        arena.setExit(new Position(x, y));
                        map[y][x] = ' ';
                    }
                    case 'E' -> {
                        EnemyMovement strategy = new RandomMovement();
                        arena.getEnemies().add(new Enemy(new Position(x, y), strategy));
                        map[y][x] = ' ';
                    }
                    case 'C' -> arena.getCoins().add(new Coins(new Position(x, y)));
                }
            }
        }

        return arena;
    }
}
