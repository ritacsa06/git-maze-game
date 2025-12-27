package model;

import model.conditions.CollectAllCoinsCondition;
import model.conditions.RiddleCondition;
import model.entities.Coins;
import model.entities.Position;
import model.riddle.Riddle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AbstractExitConditionChainTest {

    @Test
    void checkAll_returnsFalseIfFirstFails_evenIfNextWouldPass() {
        Model model = new Model();

        CollectAllCoinsCondition coinsCond = new CollectAllCoinsCondition();
        RiddleCondition riddleCond = new RiddleCondition(new Riddle("Q", "A"));
        riddleCond.solve();

        coinsCond.setNext(riddleCond);

        model.getCoins().clear();
        model.getCoins().add(new Coins(new Position(1, 1)));

        assertFalse(coinsCond.checkAll(model));
    }

    @Test
    void checkAll_returnsTrueOnlyIfAllConditionsPass() {
        Model model = new Model();

        CollectAllCoinsCondition coinsCond = new CollectAllCoinsCondition();
        RiddleCondition riddleCond = new RiddleCondition(new Riddle("Q", "A"));

        coinsCond.setNext(riddleCond);

        model.getCoins().clear();
        assertFalse(coinsCond.checkAll(model));

        riddleCond.solve();
        assertTrue(coinsCond.checkAll(model));
    }

    @Test
    void checkAll_withoutNext_equalsCanExit() {
        Model model = new Model();
        CollectAllCoinsCondition cond = new CollectAllCoinsCondition();

        model.getCoins().clear();
        assertTrue(cond.checkAll(model));

        model.getCoins().add(new Coins(new Position(1, 1)));
        assertFalse(cond.checkAll(model));
    }
}
