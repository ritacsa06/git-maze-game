package model;

import model.entities.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PositionTest {

    @Test
    public void testPosition() {
        Position p = new Position(2,3);
        assertEquals(2, p.getX());
        assertEquals(3, p.getY());
    }

    @Test
    public void testUp() {
        Position p = new Position(2, 2);
        Position expected = new Position(2, 1);
        assertEquals(expected, p.up(), "up() deve diminuir o y em 1");
    }

    @Test
    public void testDown() {
        Position p = new Position(2, 2);
        Position expected = new Position(2, 3);
        assertEquals(expected, p.down(), "down() deve aumentar o y em 1");
    }

    @Test
    public void testLeft() {
        Position p = new Position(2, 2);
        Position expected = new Position(1, 2);
        assertEquals(expected, p.left(), "left() deve diminuir o x em 1");
    }

    @Test
    public void testRight() {
        Position p = new Position(2, 2);
        Position expected = new Position(3, 2);
        assertEquals(expected, p.right(), "right() deve aumentar o x em 1");
    }
    @Test
    public void testEquals() {
        Position p1 = new Position(5,5);
        Position p2 = new Position(5,5);
        Position p3 = new Position(3,4);

        assertEquals(p1, p2, "positions iguais devem ser iguais com equals()");
        assertNotEquals(p1, p3, "positions diferentes não devem ser iguais");
    }
    @Test
    public void testHashCode() {
        Position p1 = new Position(5,5);
        Position p2 = new Position(5,5);
        Position p3 = new Position(3,4);

        assertEquals(p1.hashCode(), p2.hashCode(), "positions iguais devem ter hashCode igual");
        assertNotEquals(p1.hashCode(), p3.hashCode(), "positions diferentes devem ter hashCode diferente");
    }

}

