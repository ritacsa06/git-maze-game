package view;

import control.Controller;
import model.Model;

public class Application {
    public static void main(String[] args) throws Exception {
        Model model = new Model();
        GameView view = new GameView(100, 50); // largura x altura do ecrã
        Controller controller = new Controller(model, view);

        controller.start();
    }
}
