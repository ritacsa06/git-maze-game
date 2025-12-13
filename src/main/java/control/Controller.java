package control;

import model.Model;
import view.GameView;
import model.conditions.RiddleCondition;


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
    private final RiddleController riddleController;
    private boolean running = true;

    private static final long ENEMY_MOVE_INTERVAL_MS = 500;
    private long lastEnemyMoveTime;

    public Controller(GameView view, model.Model model) {
        this.view = view;

        // o MenuState continua igual
        this.state = new MenuState(view);
        this.lastEnemyMoveTime = System.currentTimeMillis();
        this.riddleController = new RiddleController(model);
    }

    public void start() throws IOException {
        while (running) {
            long now = System.currentTimeMillis();
            view.draw(
                    model,
                    riddleController.isActive(),
                    riddleController.getAnswer()
            );

            // 👇 SÓ atualiza inimigos se estivermos a jogar
            if (state instanceof PlayState playState) {
                if (now - lastEnemyMoveTime >= ENEMY_MOVE_INTERVAL_MS) {
                    playState.getModel().updateEnemies();
                    lastEnemyMoveTime = now;
                }
            }
            KeyStroke key = view.readInput();
            if (key == null) continue; // segurança

            if (riddleController.isActive()) {
                riddleController.handleInput(key);
                continue;
            }

            KeyType type = key.getKeyType();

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
            if (model.isAtExit()) {

                if (model.allCoinsCollected()) {
                    RiddleCondition riddleCondition = model.getRiddleCondition();

                    if (riddleCondition != null && !riddleCondition.canExit(model)) {
                        if (!riddleController.isActive()) {
                            riddleController.startRiddle();
                        }
                    } else {

                        System.out.println("YOU WIN!");
                        running = false;
                    }
                } else {

                    System.out.println("You still have coins to collect!");
                }
            }}

        view.close();
    }
}
