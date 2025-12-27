package model;

import model.entities.Enemy;
import model.entities.Position;
import model.strategy.EnemyMovement;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EnemyTest {


    private final EnemyMovement DUMMY_STRATEGY = (enemy, arena) -> enemy.getPosition();

    @Test
    public void testEnemyCreationAndPosition() {
        Enemy enemy = new Enemy(new Position(2, 2), DUMMY_STRATEGY);
        assertEquals(new Position(2, 2), enemy.getPosition());
        assertNotNull(enemy.getMovementStrategy());
    }

    @Test
    public void testSetPosition() {
        Enemy enemy = new Enemy(new Position(2, 2), DUMMY_STRATEGY);
        enemy.setPosition(new Position(5, 5));
        assertEquals(new Position(5, 5), enemy.getPosition());
    }

    @Test
    public void testMultipleEnemies() {
        Enemy e1 = new Enemy(new Position(0, 0), DUMMY_STRATEGY);
        Enemy e2 = new Enemy(new Position(5, 5), DUMMY_STRATEGY);

        assertNotEquals(e1.getPosition(), e2.getPosition());
        assertNotSame(e1, e2);
    }


    @Test
    public void testSetMovementStrategy() {
        Enemy enemy = new Enemy(new Position(1, 1), DUMMY_STRATEGY);

        EnemyMovement another = (e, a) -> new Position(99, 99);
        enemy.setMovementStrategy(another);

        assertSame(another, enemy.getMovementStrategy());
    }
}
