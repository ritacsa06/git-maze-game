package control;

import com.googlecode.lanterna.input.KeyStroke;
import control.state.EndState;
import control.state.GameState;
import control.state.MenuState;
import control.state.PlayState;
import control.state.QuitState;
import model.Model;
import model.conditions.RiddleCondition;
import view.GameView;

import java.io.IOException;

public class Controller {
    private final GameView view;

    private GameState state;
    private boolean running = true;

    private static final long ENEMY_MOVE_INTERVAL_MS = 500;
    private long lastEnemyMoveTime;

    private RiddleController riddleController; // só usado no PlayState

    public Controller(GameView view, Model model) {
        this.view = view;
        this.state = new MenuState(view);
        this.lastEnemyMoveTime = System.currentTimeMillis();
        this.riddleController = null;
    }

    public void start() throws IOException {
        while (running) {
            long now = System.currentTimeMillis();

            // --- DESENHO ---
            if (state instanceof PlayState playState) {
                Model model = playState.getModel();

                if (riddleController == null || riddleController.getModel() != model) {
                    riddleController = new RiddleController(model);
                }

                view.draw(model, riddleController.isActive(), riddleController.getAnswer());

                // inimigos mexem por tempo (pausa se estiver a responder à riddle)
                if (!riddleController.isActive() && now - lastEnemyMoveTime >= ENEMY_MOVE_INTERVAL_MS) {
                    model.updateEnemies();
                    lastEnemyMoveTime = now;
                }
            } else {
                state.draw(view);
            }

            // --- INPUT (não-bloqueante) ---
            KeyStroke key = view.pollInput();

            // Se riddle ativa, ela consome input
            if (state instanceof PlayState playState && riddleController != null && riddleController.isActive()) {
                if (key != null) riddleController.handleInput(key);

                // depois de submeter: se já pode sair, ganha
                Model model = playState.getModel();
                if (!riddleController.isActive() && canWinNow(model)) {
                    state = new EndState(view, true);
                }
            } else {
                // input normal do state
                state.handleInput(key);
                state = state.nextState();
            }

            // --- TRIGGER DA RIDDLE AO CHEGAR À SAÍDA ---
            if (state instanceof PlayState playState && riddleController != null) {
                Model model = playState.getModel();

                if (model.isAtExit() && model.allCoinsCollected()) {
                    RiddleCondition rc = model.getRiddleCondition();

                    // Se existe riddle e ainda não está resolvida -> abrir riddle
                    if (rc != null && !rc.canExit(model)) {
                        if (!riddleController.isActive()) riddleController.startRiddle();
                    } else {
                        // sem riddle, ou já resolvida -> ganhar
                        state = new EndState(view, true);
                    }
                }
            }

            if (state instanceof QuitState) running = false;

            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        view.close();
    }

    private boolean canWinNow(Model model) {
        if (!model.isAtExit()) return false;
        if (!model.allCoinsCollected()) return false;
        if (model.getRiddleCondition() != null) {
            return model.getRiddleCondition().canExit(model);
        }
        return true;
    }
}
