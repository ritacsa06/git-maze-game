package control.state;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TerminalSize;
import model.Model;
import view.GameView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LevelTransitionStateTest {

    private GameView view;
    private Model model;
    private Runnable onFinish;
    private LevelTransitionState transitionState;
    private TextGraphics graphics;

    @BeforeEach
    void setUp() {
        view = mock(GameView.class);
        model = mock(Model.class);
        onFinish = mock(Runnable.class);
        graphics = mock(TextGraphics.class);

        when(view.getGraphics()).thenReturn(graphics);
        when(view.getTerminalSize()).thenReturn(new TerminalSize(80, 24));
        when(model.getLevelNumber()).thenReturn(1);
        when(model.getCoinsCollected()).thenReturn(5);
        when(model.getCoinsTotal()).thenReturn(10);

        transitionState = new LevelTransitionState(view, model, onFinish, 1000);
    }

    @Test
    void testInitialStateIsSelf() {
        assertEquals(transitionState, transitionState.nextState());
    }

    @Test
    void testDrawShowsLevelInfo() throws IOException {
        transitionState.draw(view);

        verify(view).clear();
        verify(view).getTerminalSize();
        verify(view).getGraphics();
        verify(model).getLevelNumber();
        verify(model).getCoinsCollected();
        verify(model).getCoinsTotal();
        verify(view).refresh();
    }

    @Test
    void testEnterKeyFinishesTransition() throws IOException {
        KeyStroke enter = new KeyStroke(KeyType.Enter);
        transitionState.handleInput(enter);

        verify(onFinish).run();
        GameState next = transitionState.nextState();
        assertTrue(next instanceof PlayState);
    }

    @Test
    void testTimeoutFinishesTransition() throws IOException, InterruptedException {
        // Cria com duração muito curta
        LevelTransitionState shortTransition = new LevelTransitionState(view, model, onFinish, 10);

        // Aguarda um pouco mais que a duração
        Thread.sleep(50);

        shortTransition.handleInput(null);

        verify(onFinish).run();
        GameState next = shortTransition.nextState();
        assertTrue(next instanceof PlayState);
    }

    @Test
    void testNullKeyBeforeTimeoutDoesNotFinish() throws IOException {
        transitionState.handleInput(null);

        // onFinish não deve ser chamado antes do timeout
        verify(onFinish, never()).run();
        assertEquals(transitionState, transitionState.nextState());
    }

    @Test
    void testOtherKeysDoNotFinish() throws IOException {
        KeyStroke space = new KeyStroke(' ', false, false);
        transitionState.handleInput(space);

        verify(onFinish, never()).run();
        assertEquals(transitionState, transitionState.nextState());
    }

    @Test
    void testMultipleDrawCalls() throws IOException {
        transitionState.draw(view);
        transitionState.draw(view);
        transitionState.draw(view);

        verify(view, times(3)).clear();
        verify(view, times(3)).refresh();
    }

    @Test
    void testOnFinishCalledOnlyOnce() throws IOException {
        KeyStroke enter = new KeyStroke(KeyType.Enter);
        transitionState.handleInput(enter);
        transitionState.handleInput(enter);

        // onFinish deve ser chamado apenas uma vez
        verify(onFinish, times(1)).run();
    }
}