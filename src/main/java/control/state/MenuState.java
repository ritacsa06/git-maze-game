package control.state;

import com.googlecode.lanterna.input.KeyStroke;
import control.MenuController;
import control.command.Command;
import model.Model;
import view.GameView;
import view.MenuView;

import java.io.IOException;

public class MenuState implements GameState {

    private final MenuView menuView;
    private final MenuController menuController;
    private final GameView gameView;

    private GameState next = this;

    public MenuState(GameView gameView) {
        this.gameView = gameView;
        this.menuView = new MenuView();
        this.menuController = new MenuController();
    }

    @Override
    public void draw(GameView view) throws IOException {
        view.clear();
        var size = view.getTerminalSize();
        menuView.draw(view.getGraphics(), menuController.getSelectedIndex(), size.getColumns(), size.getRows());
        view.refresh();
    }

    @Override
    public void handleInput(KeyStroke key) throws IOException {
        Command startCmd = () -> next = new PlayState(new Model(), gameView);
        Command exitCmd  = () -> next = new QuitState();

        menuController.onKey(key, startCmd, exitCmd);

        Command pending = menuController.consumeCommand();
        if (pending != null) pending.execute();
    }

    @Override
    public GameState nextState() {
        return next;
    }
}
