package model;

import model.entities.Enemy;
import model.entities.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EnemyTest {

    @Test
    public void testEnemyCreationAndPosition() {
        Enemy enemy = new Enemy(new Position(2, 2));
        assertEquals(new Position(2, 2), enemy.getPosition());
    }

    @Test
    public void testSetPosition() {
        Enemy enemy = new Enemy(new Position(2, 2));
        enemy.setPosition(new Position(5, 5));
        assertEquals(new Position(5, 5), enemy.getPosition());
    }

    @Test
    public void testMultipleEnemies() {
        Enemy e1 = new Enemy(new Position(0, 0));
        Enemy e2 = new Enemy(new Position(5, 5));

        assertNotEquals(e1.getPosition(), e2.getPosition());
        assertNotSame(e1, e2);
    }
}