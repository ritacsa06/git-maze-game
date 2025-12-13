package control.state;

import com.googlecode.lanterna.input.KeyStroke;
import view.GameView;

import java.io.IOException;

public interface GameState {
    void draw(GameView view) throws IOException;
    void handleInput(KeyStroke key) throws IOException;
    GameState nextState();
}