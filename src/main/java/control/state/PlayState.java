package control.state;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import control.command.Command;
import model.Model;
import view.GameView;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class PlayState implements GameState {

    private final Model model;
    private final GameView view;

    private GameState next = this;
    private final Map<KeyType, Command> commands = new HashMap<>();

    public PlayState(Model model, GameView view) {
        this.model = model;
        this.view = view;

        commands.put(KeyType.ArrowUp, model::moveHeroUp);
        commands.put(KeyType.ArrowDown, model::moveHeroDown);
        commands.put(KeyType.ArrowLeft, model::moveHeroLeft);
        commands.put(KeyType.ArrowRight, model::moveHeroRight);
    }

    @Override
    public void draw(GameView view) throws IOException {
        view.draw(model);
    }

    @Override

    public void handleInput(KeyStroke key) throws IOException {

        // primeiro: se já morreu, muda logo de estado
        if (model.isGameOver()) {
            next = new EndState(view, false);
            return;
        }

        if (key == null) return;

        if (key.getKeyType() == KeyType.EOF) {
            next = new QuitState();
            return;
        }

        if (key.getKeyType() == KeyType.Character &&
                key.getCharacter() != null &&
                key.getCharacter() == 'q') {

            next = new QuitState();
            return;
        }

        Command c = commands.get(key.getKeyType());
        if (c != null) c.execute();

        if (model.hasWon()) {
            next = new EndState(view, true);
        }
    }


    @Override
    public GameState nextState() {
        return next;
    }
    public Model getModel() {
        return model;
    }
}
