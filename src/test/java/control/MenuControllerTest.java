package control;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import control.command.Command;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MenuControllerTest {

    private MenuController controller;
    private Command startCmd;
    private Command exitCmd;

    @BeforeEach
    void setUp() {
        controller = new MenuController();
        startCmd = mock(Command.class);
        exitCmd = mock(Command.class);
    }

    @Test
    void testInitialSelectedIndex() {
        assertEquals(0, controller.getSelectedIndex());
    }

    @Test
    void testArrowDownIncreasesIndex() {
        KeyStroke key = new KeyStroke(KeyType.ArrowDown);
        controller.onKey(key, startCmd, exitCmd);
        assertEquals(1, controller.getSelectedIndex());
    }

    @Test
    void testArrowUpDecreasesIndex() {
        KeyStroke down = new KeyStroke(KeyType.ArrowDown);
        controller.onKey(down, startCmd, exitCmd);

        KeyStroke up = new KeyStroke(KeyType.ArrowUp);
        controller.onKey(up, startCmd, exitCmd);
        assertEquals(0, controller.getSelectedIndex());
    }

    @Test
    void testArrowUpWrapsAround() {
        KeyStroke key = new KeyStroke(KeyType.ArrowUp);
        controller.onKey(key, startCmd, exitCmd);
        assertEquals(1, controller.getSelectedIndex());
    }

    @Test
    void testArrowDownWrapsAround() {
        KeyStroke down = new KeyStroke(KeyType.ArrowDown);
        controller.onKey(down, startCmd, exitCmd);
        controller.onKey(down, startCmd, exitCmd);
        assertEquals(0, controller.getSelectedIndex());
    }

    @Test
    void testEnterOnFirstOption() {
        controller.onKey(new KeyStroke(KeyType.Enter), startCmd, exitCmd);
        Command cmd = controller.consumeCommand();
        assertNotNull(cmd);
        assertEquals(startCmd, cmd);
    }

    @Test
    void testEnterOnSecondOption() {
        controller.onKey(new KeyStroke(KeyType.ArrowDown), startCmd, exitCmd);
        controller.onKey(new KeyStroke(KeyType.Enter), startCmd, exitCmd);
        Command cmd = controller.consumeCommand();
        assertNotNull(cmd);
        assertEquals(exitCmd, cmd);
    }

    @Test
    void testQKeyTriggersExit() {
        KeyStroke key = new KeyStroke('q', false, false);
        controller.onKey(key, startCmd, exitCmd);
        Command cmd = controller.consumeCommand();
        assertNotNull(cmd);
        assertEquals(exitCmd, cmd);
    }

    @Test
    void testConsumeCommandReturnsNull() {
        Command cmd = controller.consumeCommand();
        assertNull(cmd);
    }

    @Test
    void testConsumeCommandClearsCommand() {
        controller.onKey(new KeyStroke(KeyType.Enter), startCmd, exitCmd);
        controller.consumeCommand();
        Command cmd = controller.consumeCommand();
        assertNull(cmd);
    }

    @Test
    void testNullKeyDoesNothing() {
        controller.onKey(null, startCmd, exitCmd);
        assertEquals(0, controller.getSelectedIndex());
        assertNull(controller.consumeCommand());
    }

    @Test
    void testOtherKeysDoNothing() {
        KeyStroke key = new KeyStroke(KeyType.Tab);
        controller.onKey(key, startCmd, exitCmd);
        assertEquals(0, controller.getSelectedIndex());
        assertNull(controller.consumeCommand());
    }
}