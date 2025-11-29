package control;

import model.Model;
import view.GameView;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.io.IOException;

public class Controller {
    private final Model model;
    private final GameView view;
    private boolean running = true;

    public Controller(Model model, GameView view) {
        this.model = model;
        this.view = view;
    }

    public void start() throws IOException {
        while (running) {
            view.draw(model);

            KeyStroke key = view.readInput();
            if (key == null) continue; // segurança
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

            // vitória (opcional: por agora só termina)
            if (model.hasWon()) {
                System.out.println("YOU WIN!");
                running = false;
            }

            // mais tarde: mover herói, atualizar modelo, etc.
        }

        view.close();
    }
}
