package control.state;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TerminalSize;
import view.GameView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MenuStateTest {

    private GameView gameView;
    private MenuState menuState;
    private TextGraphics graphics;

    @BeforeEach
    void setUp() {
        gameView = mock(GameView.class);
        graphics = mock(TextGraphics.class);
        when(gameView.getGraphics()).thenReturn(graphics);
        when(gameView.getTerminalSize()).thenReturn(new TerminalSize(80, 24));

        menuState = new MenuState(gameView);
    }

    @Test
    void testInitialStateIsSelf() {
        assertEquals(menuState, menuState.nextState());
    }

    @Test
    void testDrawCallsClearAndRefresh() throws IOException {
        menuState.draw(gameView);

        verify(gameView).clear();
        verify(gameView).getTerminalSize();
        verify(gameView).getGraphics();
        verify(gameView).refresh();
    }

    @Test
    void testArrowDownChangesSelection() throws IOException {
        KeyStroke down = new KeyStroke(KeyType.ArrowDown);
        menuState.handleInput(down);

        // O estado continua a ser MenuState
        assertEquals(menuState, menuState.nextState());
    }

    @Test
    void testArrowUpChangesSelection() throws IOException {
        KeyStroke up = new KeyStroke(KeyType.ArrowUp);
        menuState.handleInput(up);

        assertEquals(menuState, menuState.nextState());
    }

    @Test
    void testEnterOnStartOption() throws IOException {
        KeyStroke enter = new KeyStroke(KeyType.Enter);
        menuState.handleInput(enter);

        GameState next = menuState.nextState();
        assertTrue(next instanceof PlayState);
    }

    @Test
    void testEnterOnExitOption() throws IOException {
        KeyStroke down = new KeyStroke(KeyType.ArrowDown);
        KeyStroke enter = new KeyStroke(KeyType.Enter);

        menuState.handleInput(down);
        menuState.handleInput(enter);

        GameState next = menuState.nextState();
        assertTrue(next instanceof QuitState);
    }

    @Test
    void testQKeyExits() throws IOException {
        KeyStroke q = new KeyStroke('q', false, false);
        menuState.handleInput(q);

        GameState next = menuState.nextState();
        assertTrue(next instanceof QuitState);
    }

    @Test
    void testNullKeyDoesNothing() throws IOException {
        menuState.handleInput(null);
        assertEquals(menuState, menuState.nextState());
    }
}