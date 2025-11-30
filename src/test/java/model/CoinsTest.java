package model;

import model.entities.Coins;
import model.entities.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CoinsTest {

    @Test
    public void testCoinsStoresPosition() {
        Position p = new Position(3, 5);
        Coins coin = new Coins(p);

        assertEquals(p, coin.getPosition());
    }

    @Test
    public void testCoinsWithMockedPosition() {

        Position mockPos = mock(Position.class);
        Coins coin = new Coins(mockPos);

        assertSame(mockPos, coin.getPosition(),
                "Coins deve guardar exatamente a referência passada no construtor");
    }
}
