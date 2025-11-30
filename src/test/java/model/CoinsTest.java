package model;

import model.entities.Coins;
import model.entities.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CoinsTest {

    @Test
    public void testCoinsCreationAndPosition() {
        Coins coin = new Coins(new Position(3, 5));
        assertEquals(new Position(3, 5), coin.getPosition());
    }

    @Test
    public void testSetPosition() {
        Coins coin = new Coins(new Position(3, 5));
        coin.setPosition(new Position(7, 8));
        assertEquals(new Position(7, 8), coin.getPosition());
    }

    @Test
    public void testMultipleCoins() {
        Coins c1 = new Coins(new Position(0, 0));
        Coins c2 = new Coins(new Position(5, 5));

        assertNotEquals(c1.getPosition(), c2.getPosition());
        assertNotSame(c1, c2);
    }
}
