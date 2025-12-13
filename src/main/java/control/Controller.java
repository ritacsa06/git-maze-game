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
    private static final long ENEMY_MOVE_INTERVAL_MS = 500;
    private long lastEnemyMoveTime = 0;

    public Controller(GameView view) {
        this.view = view;
        this.state = new MenuState(view);
        this.lastEnemyMoveTime = System.currentTimeMillis();
        this.state = new MenuState(view);
    }

    public void start() throws IOException {
        long lastEnemyMoveTime = System.currentTimeMillis();
        final long ENEMY_MOVE_INTERVAL = 500;
        while (running) {
            long currentTime = System.currentTimeMillis();

            Model model;
            if (currentTime - lastEnemyMoveTime >= ENEMY_MOVE_INTERVAL) {
                model.updateEnemies();
                lastEnemyMoveTime = currentTime;
            }
            view.draw(model);
            state.draw(view);



            KeyStroke key = view.readInput();
            if (key == null) continue;
            KeyStroke key = view.pollInput();
            if (key != null) {  // NOVO: só processa se houver tecla
                KeyType type = key.getKeyType();

            if (key.getKeyType() == KeyType.EOF) break;

            state.handleInput(key);
            state = state.nextState();
                if (type == KeyType.EOF) running = false;
                if (type == KeyType.Character && key.getCharacter() == 'q')
                    running = false;

                // movimento com as setas
                if (type == KeyType.ArrowUp)    model.moveHeroUp();
                if (type == KeyType.ArrowDown)  model.moveHeroDown();
                if (type == KeyType.ArrowLeft)  model.moveHeroLeft();
                if (type == KeyType.ArrowRight) model.moveHeroRight();
            }

            if (model.getHero().getPosition() == null) {
                System.out.println("GAME OVER!");
                running = false;
                continue;
            }

            // vitória (opcional: por agora só termina)
            if (model.hasWon()) {
                System.out.println("YOU WIN!");
                running = false;
            }

            try {
                Thread.sleep(50);  // ~20 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }


            if (state instanceof QuitState) running = false;
        }

        view.close();
    }
}

}
