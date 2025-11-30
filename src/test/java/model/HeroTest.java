package model;

import model.entities.Hero;
import model.entities.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HeroTest {

    @Test
    public void testHeroPosition() {
        Hero hero = new Hero(new Position(1,1));
        assertEquals(new Position(1,1), hero.getPosition());

        hero.setPosition(new Position(2,3));
        assertEquals(new Position(2,3), hero.getPosition());
    }
}
