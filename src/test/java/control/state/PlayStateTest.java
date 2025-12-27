package control.state;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.Model;
import view.GameView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PlayStateTest {

    private Model model;
    private GameView view;
    private PlayState playState;

    @BeforeEach
    void setUp() {
        model = mock(Model.class);
        view = mock(GameView.class);
        playState = new PlayState(model, view);
    }

    @Test
    void testInitialStateIsSelf() {
        assertEquals(playState, playState.nextState());
    }

    @Test
    void testGetModel() {
        assertEquals(model, playState.getModel());
    }

    @Test
    void testDrawCallsViewDraw() throws IOException {
        playState.draw(view);
        verify(view).draw(model);
    }

    @Test
    void testArrowUpMovesHeroUp() throws IOException {
        when(model.isGameOver()).thenReturn(false);

        KeyStroke up = new KeyStroke(KeyType.ArrowUp);
        playState.handleInput(up);

        verify(model).moveHeroUp();
    }

    @Test
    void testArrowDownMovesHeroDown() throws IOException {
        when(model.isGameOver()).thenReturn(false);

        KeyStroke down = new KeyStroke(KeyType.ArrowDown);
        playState.handleInput(down);

        verify(model).moveHeroDown();
    }

    @Test
    void testArrowLeftMovesHeroLeft() throws IOException {
        when(model.isGameOver()).thenReturn(false);

        KeyStroke left = new KeyStroke(KeyType.ArrowLeft);
        playState.handleInput(left);

        verify(model).moveHeroLeft();
    }

    @Test
    void testArrowRightMovesHeroRight() throws IOException {
        when(model.isGameOver()).thenReturn(false);

        KeyStroke right = new KeyStroke(KeyType.ArrowRight);
        playState.handleInput(right);

        verify(model).moveHeroRight();
    }

    @Test
    void testQKeyQuits() throws IOException {
        when(model.isGameOver()).thenReturn(false);

        KeyStroke q = new KeyStroke('q', false, false);
        playState.handleInput(q);

        GameState next = playState.nextState();
        assertTrue(next instanceof QuitState);
    }

    @Test
    void testEOFQuits() throws IOException {
        when(model.isGameOver()).thenReturn(false);

        KeyStroke eof = new KeyStroke(KeyType.EOF);
        playState.handleInput(eof);

        GameState next = playState.nextState();
        assertTrue(next instanceof QuitState);
    }

    @Test
    void testGameOverTransitionsToEndState() throws IOException {
        when(model.isGameOver()).thenReturn(true);
        when(model.getLevelNumber()).thenReturn(1);

        playState.handleInput(new KeyStroke(KeyType.ArrowUp));

        GameState next = playState.nextState();
        assertTrue(next instanceof EndState);
    }

    @Test
    void testNullKeyDoesNothing() throws IOException {
        when(model.isGameOver()).thenReturn(false);

        playState.handleInput(null);

        verify(model, never()).moveHeroUp();
        verify(model, never()).moveHeroDown();
        verify(model, never()).moveHeroLeft();
        verify(model, never()).moveHeroRight();
    }

    @Test
    void testOtherKeysDoNothing() throws IOException {
        when(model.isGameOver()).thenReturn(false);

        KeyStroke tab = new KeyStroke(KeyType.Tab);
        playState.handleInput(tab);

        verify(model, never()).moveHeroUp();
        verify(model, never()).moveHeroDown();
        verify(model, never()).moveHeroLeft();
        verify(model, never()).moveHeroRight();
    }

    @Test
    void testNoMovementWhenGameOver() throws IOException {
        when(model.isGameOver()).thenReturn(true);
        when(model.getLevelNumber()).thenReturn(1);

        KeyStroke up = new KeyStroke(KeyType.ArrowUp);
        playState.handleInput(up);

        verify(model, never()).moveHeroUp();
    }
}