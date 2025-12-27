package view;

import com.googlecode.lanterna.graphics.TextGraphics;
import model.Model;
import model.riddle.Riddle;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RiddleViewTest {

    private static String center(String text, int width) {
        int padding = width - text.length();
        int left = padding / 2;
        int right = padding - left;
        return " ".repeat(left) + text + " ".repeat(right);
    }

    private static String padRight(String text, int width) {
        if (text.length() >= width) return text.substring(0, width);
        return text + " ".repeat(width - text.length());
    }

    @Test
    void titleLine_isExactlyCentered() {
        TextGraphics g = mock(TextGraphics.class);
        RiddleView view = new RiddleView();

        Model model = mock(Model.class);
        when(model.getCurrentRiddle()).thenReturn(new Riddle("Q?", "x"));

        int W = 80, H = 24;
        view.draw(g, model, "", W, H);

        ArgumentCaptor<Integer> xCap = ArgumentCaptor.forClass(Integer.class);
        ArgumentCaptor<Integer> yCap = ArgumentCaptor.forClass(Integer.class);
        ArgumentCaptor<String> sCap = ArgumentCaptor.forClass(String.class);
        verify(g, atLeast(1)).putString(xCap.capture(), yCap.capture(), sCap.capture());

        int boxWidth = 40;
        int questionLines = 1;
        int boxHeight = 7 + questionLines;
        int startX = (W - boxWidth) / 2;
        int startY = (H - boxHeight) / 2;

        String title = "=== RIDDLE ===";
        String expectedTitleLine = "║" + center(title, boxWidth - 2) + "║";

        boolean found = false;
        for (int i = 0; i < sCap.getAllValues().size(); i++) {
            if (xCap.getAllValues().get(i) == startX &&
                    yCap.getAllValues().get(i) == startY + 1 &&
                    expectedTitleLine.equals(sCap.getAllValues().get(i))) {
                found = true;
                break;
            }
        }
        assertTrue(found, "Linha do título não está exatamente centrada (mata mutants do center())");
    }

    @Test
    void longQuestion_wrapsInFixedChunks_andEachLineIsPaddedToExactWidth() {
        TextGraphics g = mock(TextGraphics.class);
        RiddleView view = new RiddleView();

        String longQ = "A".repeat(100); // força wrap
        Model model = mock(Model.class);
        when(model.getCurrentRiddle()).thenReturn(new Riddle(longQ, "x"));

        int W = 80, H = 24;
        view.draw(g, model, "", W, H);

        ArgumentCaptor<Integer> xCap = ArgumentCaptor.forClass(Integer.class);
        ArgumentCaptor<Integer> yCap = ArgumentCaptor.forClass(Integer.class);
        ArgumentCaptor<String> sCap = ArgumentCaptor.forClass(String.class);
        verify(g, atLeast(1)).putString(xCap.capture(), yCap.capture(), sCap.capture());

        int boxWidth = 40;
        int maxLineLen = boxWidth - 4; // como no código
        int expectedLines = (int) Math.ceil(100.0 / maxLineLen);

        // As linhas da pergunta começam no startY+3 e têm formato:
        // "║ " + padRight(line, boxWidth - 3) + "║"
        // => tamanho total deve ser boxWidth
        int questionLinesFound = 0;
        for (String s : sCap.getAllValues()) {
            if (s.startsWith("║ ") && s.endsWith("║") && s.length() == boxWidth) {
                // provável linha de pergunta OU resposta; vamos filtrar resposta:
                if (!s.startsWith("║ Resposta: ")) {
                    questionLinesFound++;
                }
            }
        }

        assertTrue(questionLinesFound >= expectedLines,
                "Não encontrou linhas suficientes com padding exato (mata mutants do wrapText/padRight)");
    }

    @Test
    void answerLine_isExactlyTruncatedToBoxWidthMinus13() {
        TextGraphics g = mock(TextGraphics.class);
        RiddleView view = new RiddleView();

        Model model = mock(Model.class);
        when(model.getCurrentRiddle()).thenReturn(new Riddle("Q?", "x"));

        String ans = "B".repeat(500);
        view.draw(g, model, ans, 80, 24);

        ArgumentCaptor<String> sCap = ArgumentCaptor.forClass(String.class);
        verify(g, atLeast(1)).putString(anyInt(), anyInt(), sCap.capture());

        int boxWidth = 40;
        int maxAnswerLen = boxWidth - 13;

        boolean found = false;
        for (String s : sCap.getAllValues()) {
            if (s.startsWith("║ Resposta: ")) {
                String inside = s.substring("║ Resposta: ".length(), s.length() - 1);
                assertEquals(maxAnswerLen, inside.length());
                assertEquals("B".repeat(maxAnswerLen), inside);
                found = true;
                break;
            }
        }
        assertTrue(found, "Não encontrou a linha da resposta");
    }

    @Test
    void hintLine_isExactlyTheExpectedString() {
        TextGraphics g = mock(TextGraphics.class);
        RiddleView view = new RiddleView();

        Model model = mock(Model.class);
        when(model.getCurrentRiddle()).thenReturn(new Riddle("Q?", "x"));

        view.draw(g, model, "", 80, 24);

        ArgumentCaptor<String> sCap = ArgumentCaptor.forClass(String.class);
        verify(g, atLeast(1)).putString(anyInt(), anyInt(), sCap.capture());

        String hint = "║ Enter: Submeter | ESC: Cancelar║";
        assertTrue(sCap.getAllValues().stream().anyMatch(hint::equals),
                "Hint exata não foi escrita (mata mutants de strings/spacing)");
    }
}
