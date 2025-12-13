package view;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class MenuView {

    private static final int SCREEN_W = 51;
    private static final int SCREEN_H = 15;

    private static final int CARD_W = 26;
    private static final int CARD_H = 9;

    // cores
    private static final TextColor BG      = TextColor.Factory.fromString("#000000");
    private static final TextColor BORDER  = TextColor.Factory.fromString("#B04CFF"); // roxo
    private static final TextColor TITLE   = TextColor.Factory.fromString("#FFFFFF");
    private static final TextColor SUB     = TextColor.Factory.fromString("#C9A3FF"); // roxo claro
    private static final TextColor BTN_TXT = TextColor.Factory.fromString("#FFFFFF");
    private static final TextColor BTN_HI_BG  = TextColor.Factory.fromString("#FFFF33");
    private static final TextColor BTN_HI_TXT = TextColor.Factory.fromString("#000000");
    private static final TextColor HINT    = TextColor.Factory.fromString("#AAAAAA");

    public void draw(TextGraphics g, int selectedIndex) {
        // fundo sempre preto
        g.setBackgroundColor(BG);
        g.setForegroundColor(TITLE);
        g.fill(' ');

        int cardX = (SCREEN_W - CARD_W) / 2;
        int cardY = 1;

        drawCard(g, cardX, cardY, CARD_W, CARD_H, BORDER);

        int cx = cardX + CARD_W / 2;

        // título e subtítulo
        g.setForegroundColor(TITLE);
        putCentered(g, cx, cardY + 1, "LABIRINTO");

        g.setForegroundColor(SUB);
        putCentered(g, cx, cardY + 3, "◆  MENU  ◆");

        // botões
        drawButton(g, cx, cardY + 5, "START", selectedIndex == 0);
        drawButton(g, cx, cardY + 6, "QUIT",  selectedIndex == 1);

        // hint
        g.setForegroundColor(HINT);
        putCentered(g, SCREEN_W / 2, SCREEN_H - 2, "▲ ▼  ENTER   |   Q quit");
    }

    private void drawCard(TextGraphics g, int x, int y, int w, int h, TextColor borderColor) {
        // interior preto (fundo não muda)
        g.setBackgroundColor(BG);
        for (int row = 1; row < h - 1; row++) {
            for (int col = 1; col < w - 1; col++) {
                g.putString(x + col, y + row, " ");
            }
        }

        // borda colorida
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

        // reset
        g.setBackgroundColor(BG);
        g.setForegroundColor(TITLE);
    }

    private void putCentered(TextGraphics g, int centerX, int y, String text) {
        int x = centerX - text.length() / 2;
        g.putString(new TerminalPosition(x, y), text);
    }
}
