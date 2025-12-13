package control;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import control.command.Command;

public class MenuController {
    private int selectedIndex = 0;
    private Command pending = null;

    public int getSelectedIndex() {
        return selectedIndex;
    }

    public Command consumeCommand() {
        Command c = pending;
        pending = null;
        return c;
    }

    public void onKey(KeyStroke key, Command startCmd, Command exitCmd) {
        if (key == null) return;

        KeyType type = key.getKeyType();
        switch (type) {
            case ArrowUp -> selectedIndex = (selectedIndex - 1 + 2) % 2;
            case ArrowDown -> selectedIndex = (selectedIndex + 1) % 2;
            case Enter -> {
                if (selectedIndex == 0) pending = startCmd;
                else pending = exitCmd;
            }
            case Character -> {
                if (key.getCharacter() != null && key.getCharacter() == 'q') pending = exitCmd;
            }
            default -> {}
        }
    }
}