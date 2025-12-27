package view;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.Model;
import model.riddle.Riddle;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ViewMutationKillerTest {

    // helpers para procurar calls exatas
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
    void endView_victory_hasExactBorderAndCenteredTitle() {
        TextGraphics g = mock(TextGraphics.class);
        EndView view = new EndView();

        int cols = 80, rows = 24;
        view.draw(g, true, 0, cols, rows);

        // capturar chamadas putString(TerminalPosition, String)
        ArgumentCaptor<TerminalPosition> pos = ArgumentCaptor.forClass(TerminalPosition.class);
        ArgumentCaptor<String> str = ArgumentCaptor.forClass(String.class);
        verify(g, atLeast(1)).putString(pos.capture(), str.capture());

        int CARD_W = 34, CARD_H = 11;
        int cardX = (cols - CARD_W) / 2;
        int cardY = (rows - CARD_H) / 2;

        String top = "╔" + "═".repeat(CARD_W - 2) + "╗";
        String bottom = "╚" + "═".repeat(CARD_W - 2) + "╝";

        assertTrue(sawPutStringAt(pos, str, cardX, cardY, top), "Topo do card não bate certo");
        assertTrue(sawPutStringAt(pos, str, cardX, cardY + CARD_H - 1, bottom), "Fundo do card não bate certo");

        int cx = cardX + CARD_W / 2;
        String title = "VICTORY!";
        int expectedTitleX = Math.max(0, cx - title.length() / 2);

        assertTrue(sawPutStringAt(pos, str, expectedTitleX, cardY + 1, title),
                "VICTORY! não está centrado no sítio esperado");

        // botões exatos
        assertTrue(sawExact(str, "[  RESTART  ]"));
        assertTrue(sawExact(str, "[  MENU  ]"));
        assertTrue(sawExact(str, "[  QUIT  ]"));
    }

    @Test
    void endView_gameOver_centeredTitle_andNoVictory() {
        TextGraphics g = mock(TextGraphics.class);
        EndView view = new EndView();

        int cols = 80, rows = 24;
        view.draw(g, false, 1, cols, rows);

        ArgumentCaptor<TerminalPosition> pos = ArgumentCaptor.forClass(TerminalPosition.class);
        ArgumentCaptor<String> str = ArgumentCaptor.forClass(String.class);
        verify(g, atLeast(1)).putString(pos.capture(), str.capture());

        int CARD_W = 34, CARD_H = 11;
        int cardX = (cols - CARD_W) / 2;
        int cardY = (rows - CARD_H) / 2;

        int cx = cardX + CARD_W / 2;
        String title = "GAME OVER";
        int expectedTitleX = Math.max(0, cx - title.length() / 2);

        assertTrue(sawPutStringAt(pos, str, expectedTitleX, cardY + 1, title),
                "GAME OVER não está centrado no sítio esperado");
        assertFalse(sawExact(str, "VICTORY!"), "Não devia escrever VICTORY quando perde");
    }

    @Test
    void menuView_exactTopBorderWidth_andCenteredTitle() {
        TextGraphics g = mock(TextGraphics.class);
        MenuView view = new MenuView();

        int cols = 80, rows = 24;
        view.draw(g, 0, cols, rows);

        ArgumentCaptor<TerminalPosition> pos = ArgumentCaptor.forClass(TerminalPosition.class);
        ArgumentCaptor<String> str = ArgumentCaptor.forClass(String.class);
        verify(g, atLeast(1)).putString(pos.capture(), str.capture());

        int cardW = Math.max(34, Math.min(cols - 10, 64)); // clamp do MenuView
        int cardH = Math.max(11, Math.min(rows - 8, 18));
        int cardX = (cols - cardW) / 2;
        int cardY = (rows - cardH) / 2;

        String top = "╔" + "═".repeat(cardW - 2) + "╗";
        assertTrue(sawPutStringAt(pos, str, cardX, cardY, top),
                "Topo do menu não foi desenhado com o tamanho esperado");

        int cx = cardX + cardW / 2;
        String title = "LABIRINTO";
        int expectedTitleX = Math.max(0, cx - title.length() / 2);

        assertTrue(sawPutStringAt(pos, str, expectedTitleX, cardY + 2, title),
                "LABIRINTO não está centrado onde devia");
    }

    @Test
    void riddleView_exactBoxTop_andAnswerLineExists() {
        TextGraphics g = mock(TextGraphics.class);
        RiddleView view = new RiddleView();

        // model mock para controlar pergunta
        Model model = mock(Model.class);
        when(model.getCurrentRiddle()).thenReturn(new Riddle("Pergunta curta?", "x"));

        int screenW = 80, screenH = 24;
        view.draw(g, model, "abc", screenW, screenH);

        // RiddleView usa putString(int,int,String) e não TerminalPosition
        ArgumentCaptor<Integer> xCap = ArgumentCaptor.forClass(Integer.class);
        ArgumentCaptor<Integer> yCap = ArgumentCaptor.forClass(Integer.class);
        ArgumentCaptor<String> sCap = ArgumentCaptor.forClass(String.class);

        verify(g, atLeast(1)).putString(xCap.capture(), yCap.capture(), sCap.capture());

        int boxWidth = 40;
        int boxHeight = 7 + 1; // pergunta curta -> 1 linha no wrapText
        int startX = (screenW - boxWidth) / 2;
        int startY = (screenH - boxHeight) / 2;

        String top = "╔" + "═".repeat(boxWidth - 2) + "╗";

        boolean foundTop = false;
        boolean foundAnswer = false;
        boolean foundHint = false;

        for (int i = 0; i < sCap.getAllValues().size(); i++) {
            int x = xCap.getAllValues().get(i);
            int y = yCap.getAllValues().get(i);
            String s = sCap.getAllValues().get(i);

            if (x == startX && y == startY && top.equals(s)) foundTop = true;
            if (s.startsWith("║ Resposta: ")) foundAnswer = true;
            if (s.contains("Enter: Submeter")) foundHint = true;
        }

        assertTrue(foundTop, "Topo da box da riddle não bate certo");
        assertTrue(foundAnswer, "Linha 'Resposta:' não apareceu");
        assertTrue(foundHint, "Hint Enter/ESC não apareceu");
    }
}
