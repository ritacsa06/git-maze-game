package model.conditions;

import model.Model;

public abstract class AbstractExitCondition implements ExitCondition {
    private ExitCondition next;

    @Override
    public void setNext(ExitCondition next) {
        this.next = next;
    }

    @Override
    public boolean checkAll(Model model) {
        if (!canExit(model)) {
            return false;
        }

        if (next != null) {
            return next.checkAll(model);
        }

        return true;
    }
}