package control.state;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import view.GameView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class QuitStateTest {

    private QuitState quitState;
    private GameView view;

    @BeforeEach
    void setUp() {
        quitState = new QuitState();
        view = mock(GameView.class);
    }

    @Test
    void testNextStateIsAlwaysSelf() {
        assertEquals(quitState, quitState.nextState());
    }

    @Test
    void testDrawDoesNothing() throws IOException {
        quitState.draw(view);

        // Não deve fazer nada com a view
        verifyNoInteractions(view);
    }

    @Test
    void testHandleInputDoesNothing() throws IOException {
        KeyStroke key = new KeyStroke(KeyType.ArrowUp);
        quitState.handleInput(key);

        // Não deve lançar exceção e estado continua o mesmo
        assertEquals(quitState, quitState.nextState());
    }

    @Test
    void testHandleNullInput() throws IOException {
        quitState.handleInput(null);
        assertEquals(quitState, quitState.nextState());
    }
}