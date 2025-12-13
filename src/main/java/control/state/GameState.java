package control.state;

import com.googlecode.lanterna.input.KeyStroke;
import java.io.IOException;
import view.GameView;

public interface GameState {
    void draw(GameView view) throws IOException;
    void handleInput(KeyStroke key) throws IOException;

    // devolve "this" se não houver transição
    GameState nextState();
}