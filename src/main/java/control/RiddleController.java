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

    public Model getModel() {
        return model;
    }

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

    public void handleInput(KeyStroke key) {
        if (key == null) return;

        KeyType type = key.getKeyType();

        if (type == KeyType.Character && key.getCharacter() != null) {
            answer.append(key.getCharacter());

        } else if (type == KeyType.Backspace) {
            if (answer.length() > 0) answer.deleteCharAt(answer.length() - 1);

        } else if (type == KeyType.Enter) {
            if (model.answerRiddle(answer.toString())) {
                active = false;
            }
            answer.setLength(0);

        } else if (type == KeyType.Escape) {
            active = false;
            answer.setLength(0);
        }
    }
}
