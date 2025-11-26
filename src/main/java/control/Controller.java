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

            if (key.getKeyType() == KeyType.EOF) running = false;
            if (key.getKeyType() == KeyType.Character && key.getCharacter() == 'q')
                running = false;

            // mais tarde: mover herói, atualizar modelo, etc.
        }

        view.close();
    }
}
