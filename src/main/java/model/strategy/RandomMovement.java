package model.strategy;

import model.entities.Position;
import model.entities.Enemy;
import model.arena.Arena;
import java.util.Random;

public class RandomMovement implements EnemyMovement {
    private final Random random = new Random();

    @Override
    public Position getNextPosition(Enemy enemy, Arena arena) {
        Position current = enemy.getPosition();
        int direction = random.nextInt(4);

        Position next = switch (direction) {
            case 0 -> current.up();
            case 1 -> current.down();
            case 2 -> current.left();
            default -> current.right();
        };

        if (canMove(next, arena)) {
            return next;
        }

        return current;
    }

    private boolean canMove(Position p, Arena arena) {
        char[][] map = arena.getMap();
        int x = p.getX(), y = p.getY();

        if (x < 0 || y < 0 || y >= map.length || x >= map[0].length)
            return false;

        return map[y][x] != '#';
    }
}