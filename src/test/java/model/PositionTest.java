package model;

import model.entities.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PositionTest {

    @Test
    public void testPositionCreation() {
        Position p = new Position(2, 3);
        assertEquals(2, p.getX());
        assertEquals(3, p.getY());
    }

    @Test
    public void testMovementMethods() {
        Position p = new Position(5, 5);
        assertEquals(new Position(5, 4), p.up());
        assertEquals(new Position(5, 6), p.down());
        assertEquals(new Position(4, 5), p.left());
        assertEquals(new Position(6, 5), p.right());
    }

    @Test
    public void testEqualsAndHashCode() {
        Position p1 = new Position(3, 4);
        Position p2 = new Position(3, 4);
        Position p3 = new Position(5, 6);

        assertEquals(p1, p2);
        assertNotEquals(p1, p3);
        assertEquals(p1.hashCode(), p2.hashCode());
    }

    @Test
    public void testImmutability() {
        Position original = new Position(5, 5);
        original.up();
        original.down();
        assertEquals(new Position(5, 5), original);
    }

    @Test
    public void testNegativeCoordinates() {
        Position p = new Position(-5, -10);
        assertEquals(new Position(-5, -11), p.up());
        assertEquals(new Position(-6, -10), p.left());
    }
}
