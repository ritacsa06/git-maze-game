package model;

import model.conditions.RiddleCondition;
import model.riddle.Riddle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RiddleConditionTest {

    @Test
    void canExit_falseUntilSolved_trueAfterSolved_andResetWorks() {
        RiddleCondition cond = new RiddleCondition(new Riddle("Q", "A"));

        assertFalse(cond.canExit(null));

        cond.solve();
        assertTrue(cond.canExit(null));

        cond.reset();
        assertFalse(cond.canExit(null));
    }

    @Test
    void getFailureMessage_isNotNullAndMentionsRiddle() {
        RiddleCondition cond = new RiddleCondition(new Riddle("Q", "A"));

        String msg = cond.getFailureMessage();
        assertNotNull(msg);
        assertFalse(msg.isBlank());
        assertTrue(msg.toLowerCase().contains("riddle"));
    }

    @Test
    void getRiddle_returnsSameInstance() {
        Riddle r = new Riddle("Q", "A");
        RiddleCondition cond = new RiddleCondition(r);

        assertSame(r, cond.getRiddle());
    }
}
