import java.io.IOException;
import control.Controller;
import model.Model;
import view.View;


public class Application {

        public class Application {

            public static void main(String[] args) {
                // criar o modelo (estado do jogo)
                Model model = new Model();

                // criar a view (ecrã / Lanterna)
                View view = new View();

                // criar o controller, que usa ambos
                Controller controller = new Controller(model, view);

                // arrancar o jogo
                controller.start();
            }
        }
    }
}