package control;

import model.Model;
import view.GameView;
import model.conditions.RiddleCondition;


import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.io.IOException;

public class Controller {
    private final Model model;
    private final GameView view;
    private final RiddleController riddleController;
    private boolean running = true;

    public Controller(Model model, GameView view) {
        this.model = model;
        this.view = view;
        this.riddleController = new RiddleController(model);
    }

    public void start() throws IOException {
        while (running) {
            view.draw(
                    model,
                    riddleController.isActive(),
                    riddleController.getAnswer()
            );

            KeyStroke key = view.readInput();
            if (key == null) continue; // segurança

            if (riddleController.isActive()) {
                riddleController.handleInput(key);
                continue;
            }

            KeyType type = key.getKeyType();

            if (key.getKeyType() == KeyType.EOF) running = false;
            if (key.getKeyType() == KeyType.Character && key.getCharacter() == 'q')
                running = false;
            // movimento com as setas
            if (type == KeyType.ArrowUp)    model.moveHeroUp();
            if (type == KeyType.ArrowDown)  model.moveHeroDown();
            if (type == KeyType.ArrowLeft)  model.moveHeroLeft();
            if (type == KeyType.ArrowRight) model.moveHeroRight();

            if (model.getHero().getPosition() == null) {
                System.out.println("GAME OVER!");
                running = false;
                continue;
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