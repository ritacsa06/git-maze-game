package model;

import model.arena.ArenaLoader;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaLoaderTest {

    @Test
    void loadMap_level1_hasDimensionsAndKeySymbols() {
        ArenaLoader loader = new ArenaLoader();

        char[][] map = loader.loadMap("/level1.txt");

        assertNotNull(map);
        assertTrue(map.length > 0);
        assertTrue(map[0].length > 0);


        boolean hasHero = contains(map, '@');
        boolean hasExit = contains(map, 'X');
        boolean hasEnemy = contains(map, 'E');
        boolean hasCoin = contains(map, 'C');
        boolean hasWall = contains(map, '#');

        assertTrue(hasHero, "level1 deve conter '@' (hero)");
        assertTrue(hasExit, "level1 deve conter 'X' (exit)");
        assertTrue(hasEnemy, "level1 deve conter 'E' (enemy)");
        assertTrue(hasCoin, "level1 deve conter 'C' (coin)");
        assertTrue(hasWall, "level1 deve conter '#' (wall)");
    }

    private boolean contains(char[][] map, char target) {
        for (char[] row : map)
            for (char c : row)
                if (c == target) return true;
        return false;
    }
}
