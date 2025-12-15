package view;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class EndView {

    private static final int CARD_W = 34;
    private static final int CARD_H = 11;

    private static final TextColor BG = TextColor.Factory.fromString("#000000");

    // ===== VICTORY (AZUIS) =====
    private static final TextColor V_BORDER = TextColor.Factory.fromString("#3A7BFF");
    private static final TextColor V_TEXT   = TextColor.Factory.fromString("#9BB7FF");
    private static final TextColor V_HINT   = TextColor.Factory.fromString("#6A8DFF");
    private static final TextColor V_BTN    = TextColor.Factory.fromString("#FFFFFF");

    // victory highlight
    private static final TextColor VICTORY_TITLE = TextColor.Factory.fromString("#FFD700"); // amarelo

    // ===== GAME OVER (VERMELHOS) =====
    private static final TextColor G_BORDER = TextColor.Factory.fromString("#CC3333");
    private static final TextColor G_TEXT   = TextColor.Factory.fromString("#FF9999");
    private static final TextColor G_HINT   = TextColor.Factory.fromString("#FF6666");
    private static final TextColor G_BTN    = TextColor.Factory.fromString("#FFFFFF");

    // botões selecionados
    private static final TextColor BTN_HI_BG  = TextColor.Factory.fromString("#FFFFFF");
    private static final TextColor BTN_HI_TXT = TextColor.Factory.fromString("#000000");

    public void draw(TextGraphics g, boolean won, int selectedIndex, int cols, int rows) {
        g.setBackgroundColor(BG);
        g.fill(' ');

        int cardX = Math.max(0, (cols - CARD_W) / 2);
        int cardY = Math.max(0, (rows - CARD_H) / 2);

        // escolher palete
        TextColor border = won ? V_BORDER : G_BORDER;
        TextColor text   = won ? V_TEXT   : G_TEXT;
        TextColor hint   = won ? V_HINT   : G_HINT;
        TextColor btnTxt = won ? V_BTN    : G_BTN;

        drawCard(g, cardX, cardY, CARD_W, CARD_H, border);

        int cx = cardX + CARD_W / 2;

        // ===== TÍTULO =====
        if (won) {
            g.setForegroundColor(VICTORY_TITLE);
            putCentered(g, cx, cardY + 1, "VICTORY!");
        } else {
            g.setForegroundColor(G_BORDER);
            putCentered(g, cx, cardY + 1, "GAME OVER");
        }

        // subtítulo
        g.setForegroundColor(text);
        putCentered(g, cx, cardY + 3, "◆  OPTIONS  ◆");

        // botões
        drawButton(g, cx, cardY + 5, "RESTART", selectedIndex == 0, btnTxt);
        drawButton(g, cx, cardY + 6, "MENU",    selectedIndex == 1, btnTxt);
        drawButton(g, cx, cardY + 7, "QUIT",    selectedIndex == 2, btnTxt);

        // hint
        g.setForegroundColor(hint);
        int hintY = Math.min(rows - 2, cardY + CARD_H + 1);
        putCentered(g, cols / 2, hintY, "▲ ▼  ENTER   |   R restart  M menu  Q quit");
    }

    // ================= helpers =================

    private void drawCard(TextGraphics g, int x, int y, int w, int h, TextColor borderColor) {
        g.setBackgroundColor(BG);

        // interior
        for (int row = 1; row < h - 1; row++) {
            for (int col = 1; col < w - 1; col++) {
                g.putString(x + col, y + row, " ");
            }
        }

        // border
        g.setForegroundColor(borderColor);

        g.putString(new TerminalPosition(x, y), "╔" + "═".repeat(w - 2) + "╗");
        g.putString(new TerminalPosition(x, y + h - 1), "╚" + "═".repeat(w - 2) + "╝");

        for (int row = 1; row < h - 1; row++) {
            g.putString(x, y + row, "║");
            g.putString(x + w - 1, y + row, "║");
        }
    }

    private void drawButton(TextGraphics g, int centerX, int y, String label,
                            boolean selected, TextColor normalText) {

        String text = "[  " + label + "  ]";

        if (selected) {
            g.setBackgroundColor(BTN_HI_BG);
            g.setForegroundColor(BTN_HI_TXT);
        } else {
            g.setBackgroundColor(BG);
            g.setForegroundColor(normalText);
        }

        putCentered(g, centerX, y, text);

        g.setBackgroundColor(BG);
    }

    private void putCentered(TextGraphics g, int centerX, int y, String text) {
        int x = Math.max(0, centerX - text.length() / 2);
        g.putString(new TerminalPosition(x, y), text);
    }
}
