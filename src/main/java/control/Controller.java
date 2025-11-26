package control;

import model.Model;
import view.View;

public class Controller {
    private final Model model;
    private final View view;
    private boolean running = true;

    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        // por enquanto só desenha uma vez e acaba
        view.draw(model);

        // mais tarde:
        // while (running) {
        //   ler tecla (da View / Screen)
        //   alterar o Model (mover herói, etc.)
        //   view.draw(model);
        //   se ganhou ou saiu → running = false;
        // }

        view.close();
    }
}
