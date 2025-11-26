package view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;

import model.Model;

import java.io.IOException;

public class GameView {
    private final Screen screen;
    private final TextGraphics graphics;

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

    public void draw(Model model) throws IOException {
        screen.clear();

        // por agora: só para ver algo a aparecer
        graphics.putString(1, 1, "LDTS LABIRINTO :)");

        screen.refresh();
    }

    public KeyStroke readInput() throws IOException {
        return screen.readInput();
    }

    public void close() throws IOException {
        screen.close();
    }
}
