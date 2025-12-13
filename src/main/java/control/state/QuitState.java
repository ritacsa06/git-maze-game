package control.state;

import com.googlecode.lanterna.input.KeyStroke;
import java.io.IOException;
import view.GameView;

public class QuitState implements GameState {
    @Override
    public void draw(GameView view) throws IOException {
        // nada
    }

    @Override
    public void handleInput(KeyStroke key) throws IOException {
        // nada
    }

    @Override
    public GameState nextState() {
        return this;
    }
}