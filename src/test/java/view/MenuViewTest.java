package view;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MenuViewTest {

    private static final TextColor BG = TextColor.Factory.fromString("#000000");
    private static final TextColor BTN_HI_BG  = TextColor.Factory.fromString("#FFFF33");
    private static final TextColor BTN_HI_TXT = TextColor.Factory.fromString("#000000");

    private static boolean sawPutStringAt(ArgumentCaptor<TerminalPosition> posCap,
                                          ArgumentCaptor<String> strCap,
                                          int x, int y, String exact) {
        for (int i = 0; i < posCap.getAllValues().size(); i++) {
            TerminalPosition p = posCap.getAllValues().get(i);
            String s = strCap.getAllValues().get(i);
            if (p.getColumn() == x && p.getRow() == y && exact.equals(s)) return true;
        }
        return false;
    }

    private static int clamp(int v, int lo, int hi) {
        return Math.max(lo, Math.min(v, hi));
    }

    @Test
    void drawsCardTopBorder_exactWidth_minClamp() {
        TextGraphics g = mock(TextGraphics.class);
        MenuView view = new MenuView();

        int cols = 20, rows = 10; // força mínimos
        view.draw(g, 0, cols, rows);

        verify(g, atLeastOnce()).fill(' ');

        ArgumentCaptor<TerminalPosition> pos = ArgumentCaptor.forClass(TerminalPosition.class);
        ArgumentCaptor<String> str = ArgumentCaptor.forClass(String.class);
        verify(g, atLeast(1)).putString(pos.capture(), str.capture());

        int cardW = clamp(cols - 10, 34, 64); // => 34
        int cardH = clamp(rows - 8,  11, 18); // => 11

        int cardX = Math.max(0, (cols - cardW) / 2); // => 0
        int cardY = Math.max(0, (rows - cardH) / 2); // => 0

        String top = "╔" + "═".repeat(cardW - 2) + "╗";
        assertTrue(sawPutStringAt(pos, str, cardX, cardY, top));
    }

    @Test
    void drawsCardTopBorder_exactWidth_maxClamp() {
        TextGraphics g = mock(TextGraphics.class);
        MenuView view = new MenuView();

        int cols = 200, rows = 60; // força máximos
        view.draw(g, 0, cols, rows);

        ArgumentCaptor<TerminalPosition> pos = ArgumentCaptor.forClass(TerminalPosition.class);
        ArgumentCaptor<String> str = ArgumentCaptor.forClass(String.class);
        verify(g, atLeast(1)).putString(pos.capture(), str.capture());

        int cardW = clamp(cols - 10, 34, 64); // => 64
        int cardH = clamp(rows - 8,  11, 18); // => 18

        int cardX = (cols - cardW) / 2;
        int cardY = (rows - cardH) / 2;

        String top = "╔" + "═".repeat(cardW - 2) + "╗";
        assertTrue(sawPutStringAt(pos, str, cardX, cardY, top));

        // título centrado
        int cx = cardX + cardW / 2;
        String title = "LABIRINTO";
        int expectedTitleX = Math.max(0, cx - title.length() / 2);
        assertTrue(sawPutStringAt(pos, str, expectedTitleX, cardY + 2, title));
    }

    @Test
    void selectedQuit_highlightApplied_andThenResetsToBG() {
        TextGraphics g = mock(TextGraphics.class);
        MenuView view = new MenuView();

        // selectedIndex=1 => QUIT selecionado
        view.draw(g, 1, 80, 24);

        verify(g, atLeastOnce()).setBackgroundColor(BTN_HI_BG);
        verify(g, atLeastOnce()).setForegroundColor(BTN_HI_TXT);

        // depois deve voltar ao BG (mutants típicos: remover reset)
        verify(g, atLeastOnce()).setBackgroundColor(BG);
    }

    @Test
    void hintY_isMinRowsMinus2_andAtLeast0() {
        TextGraphics g = mock(TextGraphics.class);
        MenuView view = new MenuView();

        int cols = 60, rows = 8; // força clamp forte
        view.draw(g, 0, cols, rows);

        ArgumentCaptor<TerminalPosition> pos = ArgumentCaptor.forClass(TerminalPosition.class);
        ArgumentCaptor<String> str = ArgumentCaptor.forClass(String.class);
        verify(g, atLeast(1)).putString(pos.capture(), str.capture());

        int cardW = clamp(cols - 10, 34, 64);
        int cardH = clamp(rows - 8,  11, 18);
        int cardY = Math.max(0, (rows - cardH) / 2);

        int hintY = Math.min(rows - 2, cardY + cardH + 1);
        hintY = Math.max(0, hintY);

        String hint = "▲ ▼  ENTER   |   Q quit";

        boolean found = false;
        for (int i = 0; i < pos.getAllValues().size(); i++) {
            if (pos.getAllValues().get(i).getRow() == hintY && hint.equals(str.getAllValues().get(i))) {
                found = true;
                break;
            }
        }
        assertTrue(found);
    }
}
