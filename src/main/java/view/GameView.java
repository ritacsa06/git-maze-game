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
import model.entities.Position;

import java.io.IOException;

public class GameView {
    private final Screen screen;
    private final TextGraphics graphics;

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

    // helpers para estados (menu/end)
    public TextGraphics getGraphics() { return graphics; }
    public void clear() throws IOException { screen.clear(); }
    public void refresh() throws IOException { screen.refresh(); }

    public void draw(Model model) throws IOException {
        screen.clear();

        // fundo sempre preto (evita “vazar” cores de outros states)
        graphics.setBackgroundColor(TextColor.Factory.fromString("#000000"));

        char[][] map = model.getMap();

        // Desenhar o mapa (paredes, inimigos, chão)
        for (int y = 0; y < map.length; y++) {
            for (int x = 0; x < map[y].length; x++) {

                char c = map[y][x];

                if (c == '#') {
                    graphics.setForegroundColor(TextColor.Factory.fromString("#66FF66"));
                    graphics.putString(x, y, "#");
                } else if (c == 'E') {
                    graphics.setForegroundColor(TextColor.Factory.fromString("#FF5555"));
                    graphics.putString(x, y, "E");
                } else {
                    // chão: só “pinta” preto
                    graphics.putString(x, y, " ");
                }
            }
        }

        // saída
        Position exitPos = model.getExit();
        if (exitPos != null) {
            graphics.setForegroundColor(TextColor.Factory.fromString("#33CCFF"));
            graphics.putString(exitPos.getX(), exitPos.getY(), "X");
        }

        // moedas
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFF33"));
        for (var coin : model.getCoins()) {
            Position pos = coin.getPosition();
            graphics.putString(pos.getX(), pos.getY(), "C");
        }

        // Desenhar inimigos
        for (var enemy : model.getEnemies()) {
            Position pos = enemy.getPosition();
            graphics.putString(pos.getX(), pos.getY(), "E");
        }

        // Desenhar o herói
        // herói (pode morrer -> null)
        Position heroPos = model.getHero().getPosition();
        if (heroPos != null) {
            graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
            graphics.putString(heroPos.getX(), heroPos.getY(), "@");
        }

        screen.refresh();
    }

    public KeyStroke readInput() throws IOException {
        return screen.readInput();
    }

    public void close() throws IOException {
        screen.close();
    }

    public KeyStroke pollInput() throws IOException {
        return screen.pollInput();
    }
}
