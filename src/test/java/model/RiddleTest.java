package model;

import model.riddle.Riddle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RiddleTest {

    @Test
    void checkAnswer_isCaseInsensitiveAndTrims() {
        Riddle r = new Riddle("Q", "  YeS  ");

        assertTrue(r.checkAnswer("yes"));
        assertTrue(r.checkAnswer("YES"));
        assertTrue(r.checkAnswer("  yes  "));
        assertTrue(r.checkAnswer(" YeS "));
    }

    @Test
    void checkAnswer_returnsFalseOnWrongOrNull() {
        Riddle r = new Riddle("Q", "answer");

        assertFalse(r.checkAnswer(null));
        assertFalse(r.checkAnswer(""));
        assertFalse(r.checkAnswer("wrong"));
        assertFalse(r.checkAnswer(" answerx "));
    }

    @Test
    void getQuestion_returnsQuestion() {
        String q = "What is 2+2?";
        Riddle r = new Riddle(q, "4");
        assertEquals(q, r.getQuestion());
    }
}
