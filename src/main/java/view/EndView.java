package view;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class EndView {

    private static final int SCREEN_W = 51;
    private static final int SCREEN_H = 15;

    private static final int CARD_W = 28;
    private static final int CARD_H = 10;

    private static final TextColor BG = TextColor.Factory.fromString("#000000");

    // Victory theme
    private static final TextColor V_CARD_BG   = TextColor.Factory.fromString("#0B1A33"); // azul escuro
    private static final TextColor V_BORDER    = TextColor.Factory.fromString("#33CCFF"); // ciano
    private static final TextColor V_TITLE     = TextColor.Factory.fromString("#FFFFFF");
    private static final TextColor V_SUB       = TextColor.Factory.fromString("#FFFF33");
    private static final TextColor V_BTN_SEL_BG  = TextColor.Factory.fromString("#2D6BFF"); // AZUL no selecionado
    private static final TextColor V_BTN_SEL_TXT = TextColor.Factory.fromString("#FFFFFF");

    // Lose theme (total vermelho no card)
    private static final TextColor L_CARD_BG   = TextColor.Factory.fromString("#B00020"); // vermelho forte
    private static final TextColor L_BORDER    = TextColor.Factory.fromString("#FF4444");
    private static final TextColor L_TITLE     = TextColor.Factory.fromString("#FFFFFF");
    private static final TextColor L_SUB       = TextColor.Factory.fromString("#FFD1D1");
    private static final TextColor L_BTN_SEL_BG  = TextColor.Factory.fromString("#FF2D2D"); // vermelho mais vivo no selecionado
    private static final TextColor L_BTN_SEL_TXT = TextColor.Factory.fromString("#000000");

    private static final TextColor BTN_TXT = TextColor.Factory.fromString("#FFFFFF");
    private static final TextColor HINT    = TextColor.Factory.fromString("#DDDDDD");

    // selectedIndex: 0=Restart/Replay, 1=Menu, 2=Quit
    public void draw(TextGraphics g, boolean won, int selectedIndex) {
        // fundo sempre preto
        g.setBackgroundColor(BG);
        g.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
        g.fill(' ');

        int cardX = (SCREEN_W - CARD_W) / 2;
        int cardY = 1;
        int cx = cardX + CARD_W / 2;

        if (won) {
            drawCard(g, cardX, cardY, CARD_W, CARD_H, V_CARD_BG, V_BORDER);

            g.setForegroundColor(V_TITLE);
            putCentered(g, cx, cardY + 1, "VICTORY");

            g.setForegroundColor(V_SUB);
            putCentered(g, cx, cardY + 2, "★  WELL DONE  ★");

            g.setForegroundColor(V_TITLE);
            putCentered(g, cx, cardY + 4, "You escaped alive!");

            drawButton(g, cx, cardY + 6, "[  REPLAY  ]", selectedIndex == 0, V_BTN_SEL_BG, V_BTN_SEL_TXT, V_CARD_BG);
            drawButton(g, cx, cardY + 7, "[   MENU   ]", selectedIndex == 1, V_BTN_SEL_BG, V_BTN_SEL_TXT, V_CARD_BG);
            drawButton(g, cx, cardY + 8, "[   QUIT   ]", selectedIndex == 2, V_BTN_SEL_BG, V_BTN_SEL_TXT, V_CARD_BG);

        } else {
            // total vermelho no card
            drawCard(g, cardX, cardY, CARD_W, CARD_H, L_CARD_BG, L_BORDER);

            g.setForegroundColor(L_TITLE);
            putCentered(g, cx, cardY + 1, "GAME  OVER");

            g.setForegroundColor(L_SUB);
            putCentered(g, cx, cardY + 3, "You were caught!");

            drawButton(g, cx, cardY + 6, "[ RESTART ]", selectedIndex == 0, L_BTN_SEL_BG, L_BTN_SEL_TXT, L_CARD_BG);
            drawButton(g, cx, cardY + 7, "[  MENU   ]", selectedIndex == 1, L_BTN_SEL_BG, L_BTN_SEL_TXT, L_CARD_BG);
            drawButton(g, cx, cardY + 8, "[  QUIT   ]", selectedIndex == 2, L_BTN_SEL_BG, L_BTN_SEL_TXT, L_CARD_BG);
        }

        // hint (fora do card)
        g.setBackgroundColor(BG);
        g.setForegroundColor(HINT);
        putCentered(g, SCREEN_W / 2, SCREEN_H - 2, "▲ ▼  ENTER   |   R Restart   M Menu   Q Quit");
    }

    private void drawCard(TextGraphics g, int x, int y, int w, int h, TextColor cardBg, TextColor border) {
        // preencher card com cor (victory azul escuro / lose vermelho total)
        g.setBackgroundColor(cardBg);
        g.fillRectangle(new TerminalPosition(x, y), new TerminalSize(w, h), ' ');

        // borda
        g.setBackgroundColor(cardBg);
        g.setForegroundColor(border);

        g.putString(new TerminalPosition(x, y), "╔" + "═".repeat(w - 2) + "╗");
        g.putString(new TerminalPosition(x, y + h - 1), "╚" + "═".repeat(w - 2) + "╝");

        for (int r = 1; r < h - 1; r++) {
            g.putString(new TerminalPosition(x, y + r), "║");
            g.putString(new TerminalPosition(x + w - 1, y + r), "║");
        }
    }

    private void drawButton(TextGraphics g, int centerX, int y, String text,
                            boolean selected, TextColor selBg, TextColor selTxt, TextColor cardBg) {

        if (selected) {
            g.setBackgroundColor(selBg);
            g.setForegroundColor(selTxt);
        } else {
            g.setBackgroundColor(cardBg);
            g.setForegroundColor(BTN_TXT);
        }

        putCentered(g, centerX, y, text);

        // reset para o card
        g.setBackgroundColor(cardBg);
    }

    private void putCentered(TextGraphics g, int centerX, int y, String text) {
        int x = centerX - text.length() / 2;
        g.putString(new TerminalPosition(x, y), text);
    }
}
