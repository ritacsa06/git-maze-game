package control.state;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.Model;
import model.levels.LevelStrategy;
import view.EndView;
import view.GameView;

import java.io.IOException;

public class EndState implements GameState {

    private final GameView view;
    private final EndView endView;
    private final boolean won;
    private final int levelNumber; // ✅ para restart no mesmo nível

    private GameState next = this;

    // 0 = Restart/Replay, 1 = Menu, 2 = Quit
    private int selectedIndex = 0;

    public EndState(GameView view, boolean won, int levelNumber) {
        this.view = view;
        this.won = won;
        this.levelNumber = levelNumber;
        this.endView = new EndView();
    }

    @Override
    public void draw(GameView view) throws IOException {
        view.clear();
        var size = view.getTerminalSize();
        endView.draw(view.getGraphics(), won, selectedIndex, size.getColumns(), size.getRows());
        view.refresh();
    }

    @Override
    public void handleInput(KeyStroke key) throws IOException {
        if (key == null) return;

        if (key.getKeyType() == KeyType.EOF) {
            next = new QuitState();
            return;
        }

        if (key.getKeyType() == KeyType.ArrowUp) {
            selectedIndex = (selectedIndex - 1 + 3) % 3;
            return;
        }
        if (key.getKeyType() == KeyType.ArrowDown) {
            selectedIndex = (selectedIndex + 1) % 3;
            return;
        }

        if (key.getKeyType() == KeyType.Character && key.getCharacter() != null) {
            char c = Character.toLowerCase(key.getCharacter());
            if (c == 'q') { next = new QuitState(); return; }
            if (c == 'm') { next = new MenuState(view); return; }
            if (c == 'r') { restartSameLevel(); return; }
        }

        if (key.getKeyType() == KeyType.Enter) {
            if (selectedIndex == 0) restartSameLevel();
            else if (selectedIndex == 1) next = new MenuState(view);
            else next = new QuitState();
        }
    }

    private void restartSameLevel() {
        Model m = new Model();
        LevelStrategy lvl = loadLevelByNumber(levelNumber);
        if (lvl != null) m.loadLevel(lvl);
        next = new PlayState(m, view);
    }

    private LevelStrategy loadLevelByNumber(int n) {
        String className = "model.levels.Level" + n;
        try {
            Class<?> clazz = Class.forName(className);
            Object obj = clazz.getDeclaredConstructor().newInstance();
            return (LevelStrategy) obj;
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public GameState nextState() {
        return next;
    }
}
