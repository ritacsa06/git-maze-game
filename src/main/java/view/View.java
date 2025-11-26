package view;

import model.Model;

public class View {

    public View() {
        // mais tarde aqui vais criar a Screen (Lanterna)
    }

    public void draw(Model model) {
        // mais tarde vais desenhar o labirinto aqui, usando o estado do model
        System.out.println("Desenhar o labirinto aqui (por enquanto só texto)");
    }

    public void close() {
        // mais tarde aqui vais fechar a Screen (screen.stopScreen())
    }
}
