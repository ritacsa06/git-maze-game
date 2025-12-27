package control;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.Model;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RiddleControllerTest {

    private RiddleController controller;
    private Model model;

    @BeforeEach
    void setUp() {
        model = mock(Model.class);
        controller = new RiddleController(model);
    }

    @Test
    void testInitiallyNotActive() {
        assertFalse(controller.isActive());
    }

    @Test
    void testStartRiddleActivates() {
        controller.startRiddle();
        assertTrue(controller.isActive());
    }

    @Test
    void testStartRiddleClearsAnswer() {
        controller.startRiddle();
        controller.handleInput(new KeyStroke('a', false, false));
        controller.startRiddle();
        assertEquals("", controller.getAnswer());
    }

    @Test
    void testGetModel() {
        assertEquals(model, controller.getModel());
    }

    @Test
    void testCharacterInputAddsToAnswer() {
        controller.startRiddle();
        controller.handleInput(new KeyStroke('a', false, false));
        controller.handleInput(new KeyStroke('b', false, false));
        controller.handleInput(new KeyStroke('c', false, false));
        assertEquals("abc", controller.getAnswer());
    }

    @Test
    void testBackspaceRemovesCharacter() {
        controller.startRiddle();
        controller.handleInput(new KeyStroke('a', false, false));
        controller.handleInput(new KeyStroke('b', false, false));
        controller.handleInput(new KeyStroke(KeyType.Backspace));
        assertEquals("a", controller.getAnswer());
    }

    @Test
    void testBackspaceOnEmptyAnswer() {
        controller.startRiddle();
        controller.handleInput(new KeyStroke(KeyType.Backspace));
        assertEquals("", controller.getAnswer());
    }

    @Test
    void testEnterWithCorrectAnswer() {
        when(model.answerRiddle("correct")).thenReturn(true);

        controller.startRiddle();
        controller.handleInput(new KeyStroke('c', false, false));
        controller.handleInput(new KeyStroke('o', false, false));
        controller.handleInput(new KeyStroke('r', false, false));
        controller.handleInput(new KeyStroke('r', false, false));
        controller.handleInput(new KeyStroke('e', false, false));
        controller.handleInput(new KeyStroke('c', false, false));
        controller.handleInput(new KeyStroke('t', false, false));
        controller.handleInput(new KeyStroke(KeyType.Enter));

        assertFalse(controller.isActive());
        assertEquals("", controller.getAnswer());
        verify(model).answerRiddle("correct");
    }

    @Test
    void testEnterWithWrongAnswer() {
        when(model.answerRiddle("wrong")).thenReturn(false);

        controller.startRiddle();
        controller.handleInput(new KeyStroke('w', false, false));
        controller.handleInput(new KeyStroke('r', false, false));
        controller.handleInput(new KeyStroke('o', false, false));
        controller.handleInput(new KeyStroke('n', false, false));
        controller.handleInput(new KeyStroke('g', false, false));
        controller.handleInput(new KeyStroke(KeyType.Enter));

        assertTrue(controller.isActive());
        assertEquals("", controller.getAnswer());
        verify(model).answerRiddle("wrong");
    }

    @Test
    void testEscapeCancelsRiddle() {
        controller.startRiddle();
        controller.handleInput(new KeyStroke('a', false, false));
        controller.handleInput(new KeyStroke('b', false, false));
        controller.handleInput(new KeyStroke(KeyType.Escape));

        assertFalse(controller.isActive());
        assertEquals("", controller.getAnswer());
    }

    @Test
    void testNullKeyDoesNothing() {
        controller.startRiddle();
        controller.handleInput(null);
        assertTrue(controller.isActive());
        assertEquals("", controller.getAnswer());
    }

    @Test
    void testNullCharacterDoesNothing() {
        controller.startRiddle();
        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.Character);
        when(key.getCharacter()).thenReturn(null);

        controller.handleInput(key);
        assertEquals("", controller.getAnswer());
    }

    @Test
    void testOtherKeysDoNothing() {
        controller.startRiddle();
        controller.handleInput(new KeyStroke(KeyType.Tab));
        assertEquals("", controller.getAnswer());
        assertTrue(controller.isActive());
    }

    @Test
    void testInputWhenNotActive() {
        assertFalse(controller.isActive());
        controller.handleInput(new KeyStroke('a', false, false));
        assertEquals("a", controller.getAnswer());
    }
}