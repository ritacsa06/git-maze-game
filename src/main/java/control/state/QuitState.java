package control.state;

import com.googlecode.lanterna.input.KeyStroke;
import view.GameView;

import java.io.IOException;

public class QuitState implements GameState {
    @Override
    public void draw(GameView view) throws IOException { }

    @Override
    public void handleInput(KeyStroke key) throws IOException { }

    @Override
    public GameState nextState() {
        return this;
    }
}
