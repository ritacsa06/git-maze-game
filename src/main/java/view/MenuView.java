package view;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class MenuView {

    // cores
    private static final TextColor BG      = TextColor.Factory.fromString("#000000");
    private static final TextColor BORDER  = TextColor.Factory.fromString("#B04CFF"); // roxo
    private static final TextColor TITLE   = TextColor.Factory.fromString("#FFFFFF");
    private static final TextColor SUB     = TextColor.Factory.fromString("#C9A3FF"); // roxo claro
    private static final TextColor BTN_TXT = TextColor.Factory.fromString("#FFFFFF");
    private static final TextColor BTN_HI_BG  = TextColor.Factory.fromString("#FFFF33");
    private static final TextColor BTN_HI_TXT = TextColor.Factory.fromString("#000000");
    private static final TextColor HINT    = TextColor.Factory.fromString("#AAAAAA");

    // ✅ agora o card escala com o terminal
    public void draw(TextGraphics g, int selectedIndex, int cols, int rows) {
        g.setBackgroundColor(BG);
        g.setForegroundColor(TITLE);
        g.fill(' ');

        // card maior: ocupa boa parte do ecrã, com limites
        int cardW = clamp(cols - 10, 34, 64);
        int cardH = clamp(rows - 8,  11, 18);

        int cardX = Math.max(0, (cols - cardW) / 2);
        int cardY = Math.max(0, (rows - cardH) / 2);

        drawCard(g, cardX, cardY, cardW, cardH, BORDER);

        int cx = cardX + cardW / 2;

        // título grande (duas linhas, fica mais “maior”)
        g.setForegroundColor(TITLE);
        putCentered(g, cx, cardY + 2, "LABIRINTO");
        g.setForegroundColor(SUB);
        putCentered(g, cx, cardY + 4, "◆  MAIN MENU  ◆");

        // botões mais em baixo (espaçados)
        drawButton(g, cx, cardY + 7, "START", selectedIndex == 0);
        drawButton(g, cx, cardY + 9, "QUIT",  selectedIndex == 1);

        // hint em baixo do card
        g.setForegroundColor(HINT);
        int hintY = Math.min(rows - 2, cardY + cardH + 1);
        hintY = Math.max(0, hintY);
        putCentered(g, cols / 2, hintY, "▲ ▼  ENTER   |   Q quit");
    }

    private int clamp(int v, int lo, int hi) {
        return Math.max(lo, Math.min(v, hi));
    }

    private void drawCard(TextGraphics g, int x, int y, int w, int h, TextColor borderColor) {
        g.setBackgroundColor(BG);

        // interior
        for (int row = 1; row < h - 1; row++) {
            for (int col = 1; col < w - 1; col++) {
                g.putString(x + col, y + row, " ");
            }
        }

        // borda
        g.setForegroundColor(borderColor);
        g.setBackgroundColor(BG);

        g.putString(new TerminalPosition(x, y), "╔" + "═".repeat(w - 2) + "╗");
        g.putString(new TerminalPosition(x, y + h - 1), "╚" + "═".repeat(w - 2) + "╝");

        for (int row = 1; row < h - 1; row++) {
            g.putString(x, y + row, "║");
            g.putString(x + w - 1, y + row, "║");
        }
    }

    private void drawButton(TextGraphics g, int centerX, int y, String label, boolean selected) {
        String text = "[  " + label + "  ]";

        if (selected) {
            g.setBackgroundColor(BTN_HI_BG);
            g.setForegroundColor(BTN_HI_TXT);
        } else {
            g.setBackgroundColor(BG);
            g.setForegroundColor(BTN_TXT);
        }

        putCentered(g, centerX, y, text);

        g.setBackgroundColor(BG);
        g.setForegroundColor(TITLE);
    }

    private void putCentered(TextGraphics g, int centerX, int y, String text) {
        int x = Math.max(0, centerX - text.length() / 2);
        g.putString(new TerminalPosition(x, y), text);
    }
}
