package view;

import control.Controller;

public class Application {
    public static void main(String[] args) throws Exception {
        GameView view = new GameView(51, 15);
        Controller controller = new Controller(view);
        controller.start();
    }
}
