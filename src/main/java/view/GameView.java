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

    private static final int HUD_HEIGHT = 1;


    public GameView(int width, int height) throws IOException {
        Terminal terminal = new DefaultTerminalFactory()
                .setInitialTerminalSize(new TerminalSize(width, height))
                .createTerminal();

        this.screen = new TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();

        this.graphics = screen.newTextGraphics();
    }


    public GameView(Screen screen) throws IOException {
        this.screen = screen;
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();

        this.graphics = screen.newTextGraphics();
    }

    public TextGraphics getGraphics() { return graphics; }

    public TerminalSize getTerminalSize() {
        screen.doResizeIfNecessary();
        return screen.getTerminalSize();
    }

    public void clear() throws IOException {
        screen.doResizeIfNecessary();
        screen.clear();
    }

    public void refresh() throws IOException {
        screen.doResizeIfNecessary();
        screen.refresh();
    }

    public KeyStroke pollInput() throws IOException { return screen.pollInput(); }
    public KeyStroke readInput() throws IOException { return screen.readInput(); }

    public void draw(Model model) throws IOException {
        draw(model, false, "");
    }

    public void draw(Model model, boolean showingRiddle, String riddleAnswer) throws IOException {
        screen.doResizeIfNecessary();
        TerminalSize size = screen.getTerminalSize();
        screen.clear();

        char[][] map = model.getMap();
        int mapHeight = map.length;
        int mapWidth = map[0].length;

        // HUD
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        String hud = "Coins: " + model.getCoinsCollected() + "/" + model.getCoinsTotal()
                + "   Level: " + model.getLevelNumber();
        graphics.putString(1, 0, hud);

        int viewWidth = size.getColumns();
        int viewHeight = size.getRows() - HUD_HEIGHT;

        Hero hero = model.getHero();
        Position heroPos = (hero != null) ? hero.getPosition() : null;

        int anchorX = 0, anchorY = 0;
        if (heroPos != null) {
            anchorX = heroPos.getX();
            anchorY = heroPos.getY();
        } else if (model.getExit() != null) {
            anchorX = model.getExit().getX();
            anchorY = model.getExit().getY();
        }

        // câmara
        boolean fitsX = mapWidth <= viewWidth;
        boolean fitsY = mapHeight <= viewHeight;

        int camX = 0, camY = 0;
        if (!fitsX) {
            camX = anchorX - viewWidth / 2;
            camX = Math.max(0, Math.min(camX, mapWidth - viewWidth));
        }
        if (!fitsY) {
            camY = anchorY - viewHeight / 2;
            camY = Math.max(0, Math.min(camY, mapHeight - viewHeight));
        }

        int screenOffsetX = fitsX ? (viewWidth - mapWidth) / 2 : 0;
        int screenOffsetY = fitsY ? (HUD_HEIGHT + (viewHeight - mapHeight) / 2) : HUD_HEIGHT;

        // desenhar paredes / background
        graphics.setForegroundColor(TextColor.Factory.fromString("#66FF66"));
        for (int sy = 0; sy < viewHeight; sy++) {
            for (int sx = 0; sx < viewWidth; sx++) {
                int wx = camX + sx;
                int wy = camY + sy;

                int dx = sx;
                int dy = sy + HUD_HEIGHT;

                if (fitsX || fitsY) {
                    dx = screenOffsetX + sx;
                    dy = screenOffsetY + sy;
                }

                // fora do ecrã
                if (dx < 0 || dy < HUD_HEIGHT || dx >= viewWidth || dy >= size.getRows()) continue;

                // limpa sempre
                graphics.putString(dx, dy, " ");

                // só desenha parede se estiver dentro do mapa
                if (wx >= 0 && wy >= 0 && wy < mapHeight && wx < mapWidth) {
                    if (map[wy][wx] == '#') graphics.putString(dx, dy, "#");
                }
            }
        }

        // coins
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFD700"));
        for (Coins c : model.getCoins()) {
            drawChar(c.getPosition(), "C", camX, camY, screenOffsetX, screenOffsetY, fitsX, fitsY);
        }

        // enemies
        graphics.setForegroundColor(TextColor.Factory.fromString("#FF3333"));
        for (Enemy e : model.getEnemies()) {
            drawChar(e.getPosition(), "E", camX, camY, screenOffsetX, screenOffsetY, fitsX, fitsY);
        }

        // hero
        if (heroPos != null) {
            graphics.setForegroundColor(TextColor.ANSI.WHITE);
            drawChar(heroPos, "@", camX, camY, screenOffsetX, screenOffsetY, fitsX, fitsY);
        }

        // exit
        Position exit = model.getExit();
        if (exit != null) {
            graphics.setForegroundColor(TextColor.Factory.fromString("#66CCFF"));
            drawChar(exit, "X", camX, camY, screenOffsetX, screenOffsetY, fitsX, fitsY);
        }

        // riddle overlay
        if (showingRiddle) {
            riddleView.draw(graphics, model, riddleAnswer, size.getColumns(), size.getRows());
        }

        screen.refresh();
    }

    private void drawChar(Position p, String c,
                          int camX, int camY,
                          int screenOffsetX, int screenOffsetY,
                          boolean fitsX, boolean fitsY) {
        if (p == null) return;

        int sx = p.getX() - camX;
        int sy = p.getY() - camY;

        int dx = (fitsX ? (screenOffsetX + p.getX()) : sx);
        int dy = (fitsY ? (screenOffsetY + p.getY()) : (sy + HUD_HEIGHT));

        if (dx >= 0 && dy >= HUD_HEIGHT
                && dx < screen.getTerminalSize().getColumns()
                && dy < screen.getTerminalSize().getRows()) {
            graphics.putString(dx, dy, c);
        }
    }

    public void close() throws IOException {
        screen.close();
    }
}
