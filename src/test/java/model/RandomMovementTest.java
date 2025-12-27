package model;

import model.arena.Arena;
import model.entities.Enemy;
import model.entities.Position;
import model.strategy.RandomMovement;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RandomMovementTest {

    @Test
    void repeatedCalls_eventuallyMoveInOpenSpace() {
        char[][] map = {
                "     ".toCharArray(),
                "     ".toCharArray(),
                "     ".toCharArray()
        };

        Arena arena = new Arena(map);
        Enemy enemy = new Enemy(new Position(1, 1), new RandomMovement());

        Position start = enemy.getPosition();
        boolean moved = false;


        for (int i = 0; i < 200; i++) {
            Position next = enemy.getMovementStrategy().getNextPosition(enemy, arena);
            if (!next.equals(start)) {
                moved = true;
                break;
            }
        }

        assertTrue(moved,
                "Em espaço aberto, RandomMovement deve eventualmente mover o enemy");
    }

    @Test
    void neverMovesIntoWall_evenAfterManyAttempts() {
        char[][] map = {
                "#####".toCharArray(),
                "## ##".toCharArray(),
                "#####".toCharArray()
        };

        Arena arena = new Arena(map);
        Enemy enemy = new Enemy(new Position(2, 1), new RandomMovement());

        for (int i = 0; i < 200; i++) {
            Position next = enemy.getMovementStrategy().getNextPosition(enemy, arena);
            assertEquals(new Position(2, 1), next,
                    "Enemy rodeado de paredes nunca deve mexer");
        }
    }

    @Test
    void neverLeavesMapBounds_fromCorner() {
        char[][] map = {
                "     ".toCharArray(),
                "     ".toCharArray()
        };

        Arena arena = new Arena(map);
        Enemy enemy = new Enemy(new Position(0, 0), new RandomMovement());

        for (int i = 0; i < 200; i++) {
            Position next = enemy.getMovementStrategy().getNextPosition(enemy, arena);

            assertTrue(next.getX() >= 0 && next.getX() < map[0].length);
            assertTrue(next.getY() >= 0 && next.getY() < map.length);
        }
    }

    @Test
    void nextPosition_isAlwaysCurrentOrManhattanNeighbor() {
        char[][] map = {
                "     ".toCharArray(),
                "     ".toCharArray(),
                "     ".toCharArray()
        };

        Arena arena = new Arena(map);
        Enemy enemy = new Enemy(new Position(1, 1), new RandomMovement());

        for (int i = 0; i < 200; i++) {
            Position next = enemy.getMovementStrategy().getNextPosition(enemy, arena);
            int manhattan =
                    Math.abs(next.getX() - 1) +
                            Math.abs(next.getY() - 1);

            assertTrue(manhattan == 0 || manhattan == 1,
                    "Movimento deve ser no máximo 1 célula");
        }
    }
}
