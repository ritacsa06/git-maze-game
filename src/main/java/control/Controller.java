package control;

import com.googlecode.lanterna.input.KeyStroke;
import control.state.GameState;
import control.state.MenuState;
import control.state.PlayState;
import control.state.QuitState;
import view.GameView;

import java.io.IOException;

public class Controller {
    private final GameView view;

    private GameState state;
    private boolean running = true;

    private static final long ENEMY_MOVE_INTERVAL_MS = 500;
    private long lastEnemyMoveTime;

    public Controller(GameView view, model.Model model) {
        this.view = view;

        // o MenuState continua igual
        this.state = new MenuState(view);
        this.lastEnemyMoveTime = System.currentTimeMillis();
    }

    public void start() throws IOException {
        while (running) {
            long now = System.currentTimeMillis();

            // 👇 SÓ atualiza inimigos se estivermos a jogar
            if (state instanceof PlayState playState) {
                if (now - lastEnemyMoveTime >= ENEMY_MOVE_INTERVAL_MS) {
                    playState.getModel().updateEnemies();
                    lastEnemyMoveTime = now;
                }
            }

            // desenhar estado atual
            state.draw(view);

            // input
            KeyStroke key = view.pollInput();
            state.handleInput(key);
            state = state.nextState();

            if (state instanceof QuitState)
                running = false;

            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        view.close();
    }
}
