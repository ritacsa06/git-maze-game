package control.state;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.Model;
import view.EndView;
import view.GameView;

import java.io.IOException;

public class EndState implements GameState {

    private final GameView view;
    private final EndView endView;
    private final boolean won;

    private GameState next = this;

    // 0 = Restart/Replay, 1 = Menu, 2 = Quit
    private int selectedIndex = 0;

    public EndState(GameView view, boolean won) {
        this.view = view;
        this.won = won;
        this.endView = new EndView();
    }

    @Override
    public void draw(GameView view) throws IOException {
        view.clear();
        endView.draw(view.getGraphics(), won, selectedIndex);
        view.refresh();
    }

    @Override
    public void handleInput(KeyStroke key) throws IOException {
        if (key == null) return;

        if (key.getKeyType() == KeyType.EOF) {
            next = new QuitState();
            return;
        }

        // Navegação como no menu
        if (key.getKeyType() == KeyType.ArrowUp) {
            selectedIndex = (selectedIndex - 1 + 3) % 3;
            return;
        }
        if (key.getKeyType() == KeyType.ArrowDown) {
            selectedIndex = (selectedIndex + 1) % 3;
            return;
        }

        // Atalhos
        if (key.getKeyType() == KeyType.Character && key.getCharacter() != null) {
            char c = Character.toLowerCase(key.getCharacter());
            if (c == 'q') { next = new QuitState(); return; }
            if (c == 'm') { next = new MenuState(view); return; }
            if (c == 'r') { next = new PlayState(new Model(), view); return; }
        }

        // Enter confirma opção selecionada
        if (key.getKeyType() == KeyType.Enter) {
            if (selectedIndex == 0) next = new PlayState(new Model(), view); // restart/replay
            else if (selectedIndex == 1) next = new MenuState(view);
            else next = new QuitState();
        }
    }

    @Override
    public GameState nextState() {
        return next;
    }
}
