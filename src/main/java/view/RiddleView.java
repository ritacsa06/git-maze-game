package view;

import com.googlecode.lanterna.graphics.TextGraphics;
import model.Model;

public class RiddleView {

    public void draw(
            TextGraphics g,
            Model model,
            String currentAnswer,
            int screenWidth,
            int screenHeight
    ) {
        String title = "=== RIDDLE ===";
        String question = model.getCurrentRiddle().getQuestion();


        int boxWidth = 40; // largura da caixa
        int maxLineLen = boxWidth - 4;
        String[] questionLines = wrapText(question, maxLineLen);

        int boxHeight = 7 + questionLines.length; // altura da caixa incluindo título e resposta
        int startX = (screenWidth - boxWidth) / 2;
        int startY = (screenHeight - boxHeight) / 2;

        g.putString(startX, startY, "╔" + "═".repeat(boxWidth - 2) + "╗");

        g.putString(startX, startY + 1,
                "║" + center(title, boxWidth - 2) + "║");

        g.putString(startX, startY + 2,
                "║" + " ".repeat(boxWidth - 2) + "║");


        int lineY = startY + 3;
        for (String line : questionLines) {
            g.putString(startX, lineY++,
                    "║ " + padRight(line, boxWidth - 3) + "║");
        }

        g.putString(startX, lineY++,
                "║" + " ".repeat(boxWidth - 2) + "║");


        g.putString(startX, lineY++,
                "║ Resposta: " + padRight(currentAnswer, boxWidth - 13) + "║");

        g.putString(startX, lineY++,
                "║" + " ".repeat(boxWidth - 2) + "║");


        g.putString(startX, lineY,
                "║ Enter: Submeter | ESC: Cancelar║");


        g.putString(startX, startY + boxHeight - 1,
                "╚" + "═".repeat(boxWidth - 2) + "╝");
    }



    private String center(String text, int width) {
        int padding = width - text.length();
        int left = padding / 2;
        int right = padding - left;
        return " ".repeat(left) + text + " ".repeat(right);
    }

    private String padRight(String text, int width) {
        if (text.length() >= width) return text.substring(0, width);
        return text + " ".repeat(width - text.length());
    }

    private String[] wrapText(String text, int maxLen) {
        return text.split("(?<=\\G.{" + maxLen + "})");
    }
}
