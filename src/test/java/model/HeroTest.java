package model;

import model.entities.Hero;
import model.entities.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class HeroTest {

    @Test
    public void testHeroPositionGetSet() {
        Hero hero = new Hero(new Position(1, 1));
        assertEquals(new Position(1, 1), hero.getPosition());

        hero.setPosition(new Position(2, 3));
        assertEquals(new Position(2, 3), hero.getPosition());
    }

    @Test
    public void testMoveMethodsUsePosition() {

        Position pos = mock(Position.class);
        Hero hero = new Hero(pos);

        hero.moveUp();
        verify(pos).up();

        hero.moveDown();
        verify(pos).down();

        hero.moveLeft();
        verify(pos).left();

        hero.moveRight();
        verify(pos).right();
    }
}
