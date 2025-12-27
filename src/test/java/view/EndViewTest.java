package view;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class EndViewTest {

    private static final int CARD_W = 34;
    private static final int CARD_H = 11;

    private static final TextColor BG = TextColor.Factory.fromString("#000000");

    private static final TextColor V_BORDER = TextColor.Factory.fromString("#3A7BFF");
    private static final TextColor G_BORDER = TextColor.Factory.fromString("#CC3333");
    private static final TextColor VICTORY_TITLE = TextColor.Factory.fromString("#FFD700");

    private static final TextColor BTN_HI_BG  = TextColor.Factory.fromString("#FFFFFF");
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

    private static boolean sawExact(ArgumentCaptor<String> strCap, String exact) {
        return strCap.getAllValues().stream().anyMatch(exact::equals);
    }

    @Test
    void victory_ordersColors_beforeWritingTitle_andDrawsExactBorders() {
        TextGraphics g = mock(TextGraphics.class);
        EndView view = new EndView();

        int cols = 80, rows = 24;
        int cardX = Math.max(0, (cols - CARD_W) / 2);
        int cardY = Math.max(0, (rows - CARD_H) / 2);

        view.draw(g, true, 0, cols, rows);

        // fill chamado
        verify(g, atLeastOnce()).fill(' ');

        ArgumentCaptor<TerminalPosition> pos = ArgumentCaptor.forClass(TerminalPosition.class);
        ArgumentCaptor<String> str = ArgumentCaptor.forClass(String.class);
        verify(g, atLeast(1)).putString(pos.capture(), str.capture());

        String top = "╔" + "═".repeat(CARD_W - 2) + "╗";
        String bottom = "╚" + "═".repeat(CARD_W - 2) + "╝";

        assertTrue(sawPutStringAt(pos, str, cardX, cardY, top));
        assertTrue(sawPutStringAt(pos, str, cardX, cardY + CARD_H - 1, bottom));

        // título centrado
        int cx = cardX + CARD_W / 2;
        String title = "VICTORY!";
        int expectedTitleX = Math.max(0, cx - title.length() / 2);
        assertTrue(sawPutStringAt(pos, str, expectedTitleX, cardY + 1, title));

        // ordem: deve pôr a cor amarela ANTES de escrever VICTORY!
        InOrder inOrder = inOrder(g);
        inOrder.verify(g, atLeastOnce()).setForegroundColor(VICTORY_TITLE);
        inOrder.verify(g, atLeastOnce()).putString(new TerminalPosition(expectedTitleX, cardY + 1), title);
    }

    @Test
    void gameOver_usesRedTitleColor_andNeverWritesVictory() {
        TextGraphics g = mock(TextGraphics.class);
        EndView view = new EndView();

        int cols = 80, rows = 24;
        int cardX = Math.max(0, (cols - CARD_W) / 2);
        int cardY = Math.max(0, (rows - CARD_H) / 2);

        view.draw(g, false, 1, cols, rows);

        ArgumentCaptor<TerminalPosition> pos = ArgumentCaptor.forClass(TerminalPosition.class);
        ArgumentCaptor<String> str = ArgumentCaptor.forClass(String.class);
        verify(g, atLeast(1)).putString(pos.capture(), str.capture());

        int cx = cardX + CARD_W / 2;
        String title = "GAME OVER";
        int expectedTitleX = Math.max(0, cx - title.length() / 2);

        assertTrue(sawPutStringAt(pos, str, expectedTitleX, cardY + 1, title));
        assertFalse(sawExact(str, "VICTORY!"));

        // garante que usa a cor vermelha do título no modo derrota
        verify(g, atLeastOnce()).setForegroundColor(G_BORDER);
    }

    @Test
    void selectedButton_setsHighlightColors_thenResetsToBG() {
        TextGraphics g = mock(TextGraphics.class);
        EndView view = new EndView();

        // selectedIndex=2 => QUIT selecionado
        view.draw(g, true, 2, 80, 24);

        // garante highlight foi aplicado
        verify(g, atLeastOnce()).setBackgroundColor(BTN_HI_BG);
        verify(g, atLeastOnce()).setForegroundColor(BTN_HI_TXT);

        // e depois garante que voltou ao BG no fim do botão
        verify(g, atLeastOnce()).setBackgroundColor(BG);
    }

    @Test
    void hintY_isMinRowsMinus2_orCardEndPlus1() {
        TextGraphics g = mock(TextGraphics.class);
        EndView view = new EndView();

        int cols = 80, rows = 12; // pequeno para forçar min(rows-2, ...)
        view.draw(g, true, 0, cols, rows);

        ArgumentCaptor<TerminalPosition> pos = ArgumentCaptor.forClass(TerminalPosition.class);
        ArgumentCaptor<String> str = ArgumentCaptor.forClass(String.class);
        verify(g, atLeast(1)).putString(pos.capture(), str.capture());

        int cardX = Math.max(0, (cols - CARD_W) / 2);
        int cardY = Math.max(0, (rows - CARD_H) / 2);
        int hintY = Math.min(rows - 2, cardY + CARD_H + 1);

        String hint = "▲ ▼  ENTER   |   R restart  M menu  Q quit";

        boolean found = false;
        for (int i = 0; i < pos.getAllValues().size(); i++) {
            if (pos.getAllValues().get(i).getRow() == hintY && hint.equals(str.getAllValues().get(i))) {
                found = true;
                break;
            }
        }
        assertTrue(found, "Hint não apareceu no Y calculado por min(rows-2, cardY+CARD_H+1)");
    }

    @Test
    void tinyWindow_cardStartsAtZero() {
        TextGraphics g = mock(TextGraphics.class);
        EndView view = new EndView();

        // janela menor que o card => cardX/cardY devem virar 0
        view.draw(g, true, 0, 10, 5);

        ArgumentCaptor<TerminalPosition> pos = ArgumentCaptor.forClass(TerminalPosition.class);
        ArgumentCaptor<String> str = ArgumentCaptor.forClass(String.class);
        verify(g, atLeast(1)).putString(pos.capture(), str.capture());

        String top = "╔" + "═".repeat(CARD_W - 2) + "╗";
        assertTrue(sawPutStringAt(pos, str, 0, 0, top));
    }
}
