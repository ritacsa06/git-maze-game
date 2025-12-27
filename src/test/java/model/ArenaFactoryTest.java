package model;

import model.arena.Arena;
import model.arena.ArenaFactory;
import model.entities.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaFactoryTest {

    @Test
    void createArena_createsEntitiesFromMap() {

        char[][] map = new char[][]{
                "####".toCharArray(),
                "#@CX".toCharArray(),
                "# E#".toCharArray()
        };

        ArenaFactory factory = new ArenaFactory();
        Arena arena = factory.createArena(map);

        assertNotNull(arena.getHero());
        assertEquals(new Position(1, 1), arena.getHero().getPosition());

        assertEquals(new Position(3, 1), arena.getExit());

        assertEquals(1, arena.getCoins().size());
        assertEquals(new Position(2, 1), arena.getCoins().get(0).getPosition());

        assertEquals(1, arena.getEnemies().size());
        assertEquals(new Position(2, 2), arena.getEnemies().get(0).getPosition());

        // factory limpa '@', 'E', 'X' para ' ' (coins não são limpas no teu código)
        assertEquals(' ', arena.getMap()[1][1]);
        assertEquals(' ', arena.getMap()[2][2]);
        assertEquals(' ', arena.getMap()[1][3]);

        // coins ficam como 'C' no map (no teu factory não faz map[y][x]=' ')
        assertEquals('C', arena.getMap()[1][2]);
    }
}
