package model;

import model.entities.Hero;
import model.entities.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class HeroTest {

    @Test
    public void testPositionGetAndSet() {
        Hero hero = new Hero(new Position(1, 1));
        assertEquals(new Position(1, 1), hero.getPosition());

        hero.setPosition(new Position(2, 3));
        assertEquals(new Position(2, 3), hero.getPosition());
    }

    @Test
    public void testMovementMethodsReturnNewPositions() {
        Hero hero = new Hero(new Position(5, 5));
        assertEquals(new Position(5, 4), hero.moveUp());
        assertEquals(new Position(5, 6), hero.moveDown());
        assertEquals(new Position(4, 5), hero.moveLeft());
        assertEquals(new Position(6, 5), hero.moveRight());
        assertEquals(new Position(5, 5), hero.getPosition()); // Posição não muda
    }

    @Test
    public void testCoinCollection() {
        Hero hero = new Hero(new Position(0, 0));
        assertEquals(0, hero.getCoins_sum());

        hero.catching_coins();
        assertEquals(1, hero.getCoins_sum());

        hero.catching_coins();
        hero.catching_coins();
        assertEquals(3, hero.getCoins_sum());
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