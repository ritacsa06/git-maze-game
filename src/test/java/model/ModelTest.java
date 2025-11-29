package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ModelTest {

    private Model model;

    @BeforeEach
    public void setUp() {
        model = new Model();
    }

    @Test
    public void testHeroInitialization() {
        assertNotNull(model.getHero(), "O herói deve ser inicializado");
    }

    @Test
    public void testExitInitialization() {
        assertNotNull(model.getExit(), "A saída deve ser inicializada");
    }

    @Test
    public void testMoveHeroIntoWall() {
        Hero hero = model.getHero();
        Position original = hero.getPosition();


        Position up = original.up();
        if (up.getY() >= 0 && model.getMap()[up.getY()][up.getX()] == '#') {
            model.moveHeroUp();
            assertEquals(original, hero.getPosition(), "O herói não deve mover para uma parede");

        }
    }
}