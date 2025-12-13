package view;

import control.Controller;
import model.Model;

public class Application {
    public static void main(String[] args) throws Exception {
        GameView view = new GameView(51, 15);

        // cria o modelo (como antes)
        Model model = new Model();

        // passa view + model ao controller
        Controller controller = new Controller(view, model);
        controller.start();
    }
}
