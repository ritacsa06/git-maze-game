package control.state;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.Model;
import view.GameView;

import java.io.IOException;

public class LevelTransitionState implements GameState {
    private final GameView view;
    private final Model model;
    private final Runnable onFinish;
    private final long start;
    private final long durationMs;

    private GameState next = this;

    public LevelTransitionState(GameView view, Model model, Runnable onFinish, long durationMs) {
        this.view = view;
        this.model = model;
        this.onFinish = onFinish;
        this.durationMs = durationMs;
        this.start = System.currentTimeMillis();
    }

    @Override
    public void draw(GameView view) throws IOException {
        view.clear();

        var g = view.getGraphics();
        var size = view.getTerminalSize();

        String line1 = "Level " + model.getLevelNumber() + " complete!";
        String line2 = "Coins: " + model.getCoinsCollected() + "/" + model.getCoinsTotal();
        String line3 = "Loading next level...";

        int cx = size.getColumns() / 2;
        int cy = size.getRows() / 2;

        g.putString(Math.max(0, cx - line1.length()/2), cy - 1, line1);
        g.putString(Math.max(0, cx - line2.length()/2), cy, line2);
        g.putString(Math.max(0, cx - line3.length()/2), cy + 1, line3);

        view.refresh();
    }

    @Override
    public void handleInput(KeyStroke key) {
        if (key != null && key.getKeyType() == KeyType.Enter) {
            finish();
        }
        if (System.currentTimeMillis() - start >= durationMs) {
            finish();
        }
    }

    private void finish() {
        onFinish.run();
        next = new PlayState(model, view);
    }

    @Override
    public GameState nextState() { return next; }
}
