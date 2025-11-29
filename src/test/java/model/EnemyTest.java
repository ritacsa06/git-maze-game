package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EnemyTest {

    @Test
    public void testEnemyCreation() {
        Enemy e = new Enemy(new Position(2,2));
        assertEquals(new Position(2,2), e.getPosition());
    }
}
