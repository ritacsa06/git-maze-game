package control.state;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import view.GameView;

import java.io.IOException;

public class EndState implements GameState {

    private final GameView view;
    private final boolean won;
    private GameState next = this;

    public EndState(GameView view, boolean won) {
        this.view = view;
        this.won = won;
    }

    @Override
    public void draw(GameView view) throws IOException {
        view.clear();
        var g = view.getGraphics();

        g.setBackgroundColor(TextColor.Factory.fromString("#000000"));
        g.fill(' ');

        g.setForegroundColor(TextColor.Factory.fromString(won ? "#55FF55" : "#FF5555"));
        g.putString(new TerminalPosition(2, 2), won ? "YOU WIN!" : "GAME OVER!");

        g.setForegroundColor(TextColor.Factory.fromString("#CCCCCC"));
        g.putString(new TerminalPosition(2, 4), "[R]estart   [M]enu   [Q]uit");

        view.refresh();
    }

    @Override
    public void handleInput(KeyStroke key) throws IOException {
        if (key == null) return;
        if (key.getKeyType() == KeyType.EOF) { next = new QuitState(); return; }

        if (key.getKeyType() != KeyType.Character || key.getCharacter() == null) return;
        char c = Character.toLowerCase(key.getCharacter());

        switch (c) {
            case 'r' -> next = new PlayState(new model.Model(), view);
            case 'm' -> next = new MenuState(view);
            case 'q' -> next = new QuitState();
            default -> {}
        }
    }

    @Override
    public GameState nextState() {
        return next;
    }
}