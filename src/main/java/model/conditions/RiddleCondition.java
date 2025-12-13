package model.conditions;

import model.Model;
import model.riddle.Riddle;

public class RiddleCondition extends AbstractExitCondition {
    private final Riddle riddle;
    private boolean riddleSolved = false;

    public RiddleCondition(Riddle riddle) {
        this.riddle = riddle;
    }

    @Override
    public boolean canExit(Model model) {
        return riddleSolved;
    }

    @Override
    public String getFailureMessage() {
        return "You sill have to answer the riddle!";
    }

    public Riddle getRiddle() {
        return riddle;
    }

    public void solve() {
        this.riddleSolved = true;
    }

    public void reset() {
        this.riddleSolved = false;
    }
}
