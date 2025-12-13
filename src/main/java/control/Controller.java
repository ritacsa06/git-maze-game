package control;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import control.state.GameState;
import control.state.MenuState;
import control.state.QuitState;
import view.GameView;

import java.io.IOException;

public class Controller {
    private final GameView view;
    private GameState state;
    private boolean running = true;

    public Controller(GameView view) {
        this.view = view;
        this.state = new MenuState(view); // estado inicial
    }

    public void start() throws IOException {
        while (running) {
            state.draw(view);

            KeyStroke key = view.readInput();
            if (key == null) continue;

            if (key.getKeyType() == KeyType.EOF) {
                running = false;
                break;
            }

            state.handleInput(key);
            state = state.nextState();

            if (state instanceof QuitState) running = false;
        }

        view.close();
    }
}