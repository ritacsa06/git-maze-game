package view;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class MenuView {

    public void draw(TextGraphics g, int selectedIndex) {
        g.setBackgroundColor(TextColor.Factory.fromString("#1b1b1b"));
        g.fill(' ');

        g.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
        g.putString(new TerminalPosition(2, 2), "LABIRINTO");

        String[] options = {"Start", "Exit"};
        int baseY = 6;

        for (int i = 0; i < options.length; i++) {
            boolean selected = (i == selectedIndex);
            g.setForegroundColor(TextColor.Factory.fromString(selected ? "#FFFF33" : "#CCCCCC"));
            g.putString(new TerminalPosition(4, baseY + i), (selected ? "> " : "  ") + options[i]);
        }

        g.setForegroundColor(TextColor.Factory.fromString("#888888"));
        g.putString(new TerminalPosition(2, baseY + options.length + 2), "Up/Down + Enter | q para sair");
    }
}