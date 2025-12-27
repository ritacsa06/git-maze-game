package model;

import model.entities.Hero;
import model.entities.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ModelGameOverTest {

    @Test
    void movementDoesNothingAfterGameOver() {
        Model model = new Model();
        Hero hero = model.getHero();


        hero.setPosition(null);
        assertTrue(model.isGameOver());

        model.moveHeroRight();
        model.moveHeroLeft();
        model.moveHeroUp();
        model.moveHeroDown();

        assertNull(hero.getPosition());
    }

    @Test
    void updateEnemiesDoesNothingAfterGameOver() {
        Model model = new Model();
        Hero hero = model.getHero();

        hero.setPosition(null);
        assertTrue(model.isGameOver());


        model.updateEnemies();
        assertNull(hero.getPosition());
    }
}
