package model;

import model.entities.Hero;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ModelWinLogicTest {

    @Test
    void hasWon_falseIfNotAtExit_evenIfOtherConditionsTrue() {
        Model model = new Model();
        Hero hero = model.getHero();


        model.getCoins().clear();
        model.getRiddleCondition().solve();


        hero.setPosition(hero.getPosition()); // fica onde está
        assertFalse(model.isAtExit());

        assertFalse(model.hasWon());
    }

    @Test
    void hasWon_falseIfCoinsNotCollected_evenIfAtExitAndRiddleSolved() {
        Model model = new Model();
        Hero hero = model.getHero();


        if (model.getCoins().isEmpty()) fail("Este teste assume que o level tem coins");

        model.getRiddleCondition().solve();
        hero.setPosition(model.getExit());

        assertTrue(model.isAtExit());
        assertFalse(model.allCoinsCollected());
        assertFalse(model.hasWon());
    }

    @Test
    void hasWon_falseIfRiddleNotSolved_evenIfAtExitAndNoCoins() {
        Model model = new Model();
        Hero hero = model.getHero();

        model.getCoins().clear();     // coins ok
        hero.setPosition(model.getExit()); // na exit

        assertTrue(model.isAtExit());
        assertTrue(model.allCoinsCollected());


        assertFalse(model.hasWon());
    }

    @Test
    void hasWon_trueOnlyWhenAllConditionsTrue() {
        Model model = new Model();
        Hero hero = model.getHero();

        model.getCoins().clear();
        model.getRiddleCondition().solve();
        hero.setPosition(model.getExit());

        assertTrue(model.hasWon());
    }
}
