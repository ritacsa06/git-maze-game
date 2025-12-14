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
        Terminal terminal = new DefaultTerminalFactory().createTerminal();

        this.screen = new TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();

        this.graphics = screen.newTextGraphics();
    }

    public TextGraphics getGraphics() { return graphics; }
    public TerminalSize getTerminalSize() {
        return screen.getTerminalSize();
    }
    public void clear() throws IOException { screen.clear(); }
    public void refresh() throws IOException { screen.refresh(); }

    // Input não bloqueante (para o tempo continuar a contar)
    public KeyStroke pollInput() throws IOException { return screen.pollInput(); }

    // (se alguma parte antiga do projeto ainda chamar isto)
    public KeyStroke readInput() throws IOException { return screen.readInput(); }

    // compatibilidade com states antigos
    public void draw(Model model) throws IOException {
        draw(model, false, "");
    }

    public void draw(Model model, boolean showingRiddle, String riddleAnswer) throws IOException {

        screen.doResizeIfNecessary();
        TerminalSize size = screen.getTerminalSize();


        screen.clear();
        graphics.setBackgroundColor(TextColor.Factory.fromString("#000000"));

        char[][] map = model.getMap();

        int mapWidth = map[0].length;
        int mapHeight = map.length;


        int offsetX = (size.getColumns() - mapWidth) / 2;
        int offsetY = (size.getRows() - mapHeight) / 2;

        // paredes (verde)
        graphics.setForegroundColor(TextColor.Factory.fromString("#66FF66"));
        for (int y = 0; y < map.length; y++) {
            for (int x = 0; x < map[y].length; x++) {
                if (map[y][x] == '#')  graphics.putString(offsetX + x, offsetY + y, "#");
                else
                    graphics.putString(offsetX + x, offsetY + y, " ");
            }
        }

        // coins (amarelas)
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFD700"));
        for (Coins c : model.getCoins()) {
            Position p = c.getPosition();
            graphics.putString(offsetX + p.getX(), offsetY + p.getY(), "C");
        }

        // inimigos (vermelhos)
        graphics.setForegroundColor(TextColor.Factory.fromString("#FF3333"));
        for (Enemy e : model.getEnemies()) {
            Position p = e.getPosition();
            graphics.putString(offsetX + p.getX(), offsetY + p.getY(), "E");
        }

        // herói (branco) — não desenha se morreu
        Hero hero = model.getHero();
        if (hero != null && hero.getPosition() != null) {
            graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
            Position p = hero.getPosition();
            graphics.putString(offsetX + p.getX(), offsetY + p.getY(), "@");
        }

        // saída (azul clarinho)
        Position exit = model.getExit();
        if (exit != null) {
            graphics.setForegroundColor(TextColor.Factory.fromString("#66CCFF"));
            graphics.putString(offsetX + exit.getX(), offsetY + exit.getY(), "X");
        }

        if (showingRiddle) {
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

