package control;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.Model;

public class RiddleController {

    private final Model model;
    private boolean active = false;
    private final StringBuilder answer = new StringBuilder();

    public RiddleController(Model model) {
        this.model = model;
    }

    // Ativar a charada
    public void startRiddle() {
        active = true;
        answer.setLength(0);
    }

    public boolean isActive() {
        return active;
    }

    public String getAnswer() {
        return answer.toString();
    }

    // Processar input enquanto a riddle está ativa
    public void handleInput(KeyStroke key) {
        KeyType type = key.getKeyType();

        if (type == KeyType.Character) {
            answer.append(key.getCharacter());

        } else if (type == KeyType.Backspace) {
            if (answer.length() > 0)
                answer.deleteCharAt(answer.length() - 1);

        } else if (type == KeyType.Enter) {
            if (model.answerRiddle(answer.toString())) {
                active = false; // sucesso
            }
            answer.setLength(0);

        } else if (type == KeyType.Escape) {
            active = false;
            answer.setLength(0);
        }
    }
}