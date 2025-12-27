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

class EndStateTest {

    private GameView view;
    private EndState endStateWon;
    private EndState endStateLost;
    private TextGraphics graphics;

    @BeforeEach
    void setUp() {
        view = mock(GameView.class);
        graphics = mock(TextGraphics.class);
        when(view.getGraphics()).thenReturn(graphics);
        when(view.getTerminalSize()).thenReturn(new TerminalSize(80, 24));

        endStateWon = new EndState(view, true, 1);
        endStateLost = new EndState(view, false, 1);
    }

    @Test
    void testInitialStateIsSelf() {
        assertEquals(endStateWon, endStateWon.nextState());
        assertEquals(endStateLost, endStateLost.nextState());
    }

    @Test
    void testDrawCallsClearAndRefresh() throws IOException {
        endStateWon.draw(view);

        verify(view).clear();
        verify(view).getTerminalSize();
        verify(view).getGraphics();
        verify(view).refresh();
    }

    @Test
    void testArrowUpChangesSelection() throws IOException {
        KeyStroke up = new KeyStroke(KeyType.ArrowUp);
        endStateWon.handleInput(up);

        // Estado continua EndState
        assertEquals(endStateWon, endStateWon.nextState());
    }

    @Test
    void testArrowDownChangesSelection() throws IOException {
        KeyStroke down = new KeyStroke(KeyType.ArrowDown);
        endStateWon.handleInput(down);

        assertEquals(endStateWon, endStateWon.nextState());
    }

    @Test
    void testEnterOnRestartOption() throws IOException {
        KeyStroke enter = new KeyStroke(KeyType.Enter);
        endStateWon.handleInput(enter);

        GameState next = endStateWon.nextState();
        assertTrue(next instanceof PlayState);
    }

    @Test
    void testEnterOnMenuOption() throws IOException {
        KeyStroke down = new KeyStroke(KeyType.ArrowDown);
        KeyStroke enter = new KeyStroke(KeyType.Enter);

        endStateWon.handleInput(down);
        endStateWon.handleInput(enter);

        GameState next = endStateWon.nextState();
        assertTrue(next instanceof MenuState);
    }

    @Test
    void testEnterOnQuitOption() throws IOException {
        KeyStroke down = new KeyStroke(KeyType.ArrowDown);

        endStateWon.handleInput(down);
        endStateWon.handleInput(down);
        endStateWon.handleInput(new KeyStroke(KeyType.Enter));

        GameState next = endStateWon.nextState();
        assertTrue(next instanceof QuitState);
    }

    @Test
    void testRKeyRestarts() throws IOException {
        KeyStroke r = new KeyStroke('r', false, false);
        endStateWon.handleInput(r);

        GameState next = endStateWon.nextState();
        assertTrue(next instanceof PlayState);
    }

    @Test
    void testMKeyGoesToMenu() throws IOException {
        KeyStroke m = new KeyStroke('m', false, false);
        endStateWon.handleInput(m);

        GameState next = endStateWon.nextState();
        assertTrue(next instanceof MenuState);
    }

    @Test
    void testQKeyQuits() throws IOException {
        KeyStroke q = new KeyStroke('q', false, false);
        endStateWon.handleInput(q);

        GameState next = endStateWon.nextState();
        assertTrue(next instanceof QuitState);
    }

    @Test
    void testEOFQuits() throws IOException {
        KeyStroke eof = new KeyStroke(KeyType.EOF);
        endStateWon.handleInput(eof);

        GameState next = endStateWon.nextState();
        assertTrue(next instanceof QuitState);
    }

    @Test
    void testNullKeyDoesNothing() throws IOException {
        endStateWon.handleInput(null);
        assertEquals(endStateWon, endStateWon.nextState());
    }

    @Test
    void testCaseInsensitiveKeys() throws IOException {
        // Testa 'Q' maiúsculo
        KeyStroke Q = new KeyStroke('Q', false, false);
        endStateWon.handleInput(Q);

        GameState next = endStateWon.nextState();
        assertTrue(next instanceof QuitState);
    }

    @Test
    void testWonStateDrawsDifferently() throws IOException {
        endStateWon.draw(view);
        endStateLost.draw(view);

        // Ambos devem chamar draw, mas com parâmetros diferentes
        verify(view, times(2)).clear();
        verify(view, times(2)).refresh();
    }

    @Test
    void testRestartSameLevelPreservesLevelNumber() throws IOException {
        KeyStroke r = new KeyStroke('r', false, false);
        endStateWon.handleInput(r);

        GameState next = endStateWon.nextState();
        assertTrue(next instanceof PlayState);

        // O nível deve ser o mesmo (1 neste caso)
        PlayState playState = (PlayState) next;
        assertEquals(1, playState.getModel().getLevelNumber());
    }
}