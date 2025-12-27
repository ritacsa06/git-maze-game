package model;

import model.entities.Hero;
import model.entities.Coins;
import model.entities.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ModelSimpleQueriesTest {

    @Test
    void allCoinsCollected_trueWhenEmpty_falseWhenNotEmpty() {
        Model model = new Model();

        model.getCoins().clear();
        assertTrue(model.allCoinsCollected());

        model.getCoins().add(new Coins(new Position(1, 1)));
        assertFalse(model.allCoinsCollected());
    }

    @Test
    void isAtExit_falseWhenHeroNull_orNotOnExit_trueWhenOnExit() {
        Model model = new Model();
        Hero hero = model.getHero();


        hero.setPosition(hero.getPosition());
        boolean couldBeAtExit = model.isAtExit(); // não assumo nada do mapa

        hero.setPosition(new Position(0, 0));
        assertFalse(model.isAtExit(), "0,0 normalmente não é a exit; se for, muda para outra");

        hero.setPosition(model.getExit());
        assertTrue(model.isAtExit());


        hero.setPosition(null);
        assertFalse(model.isAtExit());
    }
}
