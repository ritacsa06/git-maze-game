package view;

import com.googlecode.lanterna.TerminalSize;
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
    private final RiddleView riddleView = new RiddleView();

    public GameView(int width, int height) throws IOException {
        // configurar tamanho do terminal
        TerminalSize size = new TerminalSize(width, height);

        Terminal terminal = new DefaultTerminalFactory()
                .setInitialTerminalSize(size)
                .createTerminal();

        this.screen = new TerminalScreen(terminal);

        screen.setCursorPosition(null); // esconder cursor
        screen.startScreen();           // iniciar ecrã
        screen.doResizeIfNecessary();

        this.graphics = screen.newTextGraphics();
    }

    public void draw(
            Model model,
            boolean showingRiddle,
            String riddleAnswer
    ) throws IOException {
        screen.clear();

        char[][] map = model.getMap();

        // Desenhar o mapa (paredes, inimigos, chão)
        for (int y = 0; y < map.length; y++) {
            for (int x = 0; x < map[y].length; x++) {

                char c = map[y][x];

                if (c == '#') {
                    graphics.putString(x, y, "#");   // parede
                } else if (c == 'E') {
                    graphics.putString(x, y, "E");   // inimigo (se já estiveres a usar)
                } else {
                    graphics.putString(x, y, " ");   // chão vazio
                }
            }
        }

        // Desenhar a saída (X) pela posição guardada no Model
        Position exitPos = model.getExit();
        if (exitPos != null) {
            graphics.putString(exitPos.getX(), exitPos.getY(), "X");
        }
        for (var coin : model.getCoins()) {
            Position pos = coin.getPosition();
            graphics.putString(pos.getX(), pos.getY(), "C");
        }

        // Desenhar o herói
        Position heroPos = model.getHero().getPosition();
        graphics.putString(heroPos.getX(), heroPos.getY(), "@");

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

    public KeyStroke readInput() throws IOException {
        return screen.readInput();
    }

    public void close() throws IOException {
        screen.close();
    }
}
