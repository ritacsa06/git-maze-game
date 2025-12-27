package model;

import model.conditions.CollectAllCoinsCondition;
import model.entities.Coins;
import model.entities.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CollectAllCoinsConditionTest {

    @Test
    void canExit_falseWhenCoinsExist_trueWhenNoCoins() {
        Model model = new Model();
        CollectAllCoinsCondition cond = new CollectAllCoinsCondition();

        model.getCoins().clear();
        model.getCoins().add(new Coins(new Position(1, 1)));
        assertFalse(cond.canExit(model));

        model.getCoins().clear();
        assertTrue(cond.canExit(model));
    }

    @Test
    void failureMessage_mentionsCoins() {
        CollectAllCoinsCondition cond = new CollectAllCoinsCondition();

        String msg = cond.getFailureMessage();
        assertNotNull(msg);
        assertFalse(msg.isBlank());
        assertTrue(msg.toLowerCase().contains("coin"));
    }
}
