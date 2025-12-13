package view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;

import model.Model;
import model.entities.*;

import java.io.IOException;

public class GameView {
    private final Screen screen;
    private final TextGraphics graphics;
    private final RiddleView riddleView = new RiddleView();

    public GameView(int width, int height) throws IOException {
        TerminalSize size = new TerminalSize(width, height);

        Terminal terminal = new DefaultTerminalFactory()
                .setInitialTerminalSize(size)
                .createTerminal();

        this.screen = new TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();

        this.graphics = screen.newTextGraphics();
    }

    // usados pelos states
    public TextGraphics getGraphics() { return graphics; }
    public void clear() throws IOException { screen.clear(); }
    public void refresh() throws IOException { screen.refresh(); }
    public KeyStroke pollInput() throws IOException { return screen.pollInput(); }

    public void draw(Model model) throws IOException {
    public void draw(
            Model model,
            boolean showingRiddle,
            String riddleAnswer
    ) throws IOException {
        screen.clear();
        graphics.setBackgroundColor(TextColor.Factory.fromString("#000000"));

        char[][] map = model.getMap();

        // paredes
        graphics.setForegroundColor(TextColor.Factory.fromString("#66FF66"));
        for (int y = 0; y < map.length; y++) {
            for (int x = 0; x < map[y].length; x++) {
                if (map[y][x] == '#') {
                    graphics.putString(x, y, "#");
                }
            }
        }

        // coins 🟡
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFD700"));
        for (Coins c : model.getCoins()) {
            Position p = c.getPosition();
            graphics.putString(p.getX(), p.getY(), "C");
        }

        // inimigos 🔴
        graphics.setForegroundColor(TextColor.Factory.fromString("#FF3333"));
        for (Enemy e : model.getEnemies()) {
            Position p = e.getPosition();
            graphics.putString(p.getX(), p.getY(), "E");
        }

        // herói ⚪
        Hero hero = model.getHero();
        if (hero != null && hero.getPosition() != null) {
            graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
            Position p = hero.getPosition();
            graphics.putString(p.getX(), p.getY(), "@");
        }

        // saída 🟢
        Position exit = model.getExit();
        if (exit != null) {
            graphics.setForegroundColor(TextColor.Factory.fromString("#66CCFF"));
            graphics.putString(exit.getX(), exit.getY(), "X");
        }

        if (showingRiddle) {
            TerminalSize size = screen.getTerminalSize();

            riddleView.draw(
                    graphics,
                    model,
                    riddleAnswer,
                    size.getColumns(),
                    size.getRows()
            );
        }

        screen.refresh();
    }

    public void close() throws IOException {
        screen.close();
    }
}
