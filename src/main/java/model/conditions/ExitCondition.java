package model.conditions;

import model.Model;

public interface ExitCondition {
    boolean canExit(Model model);
    String getFailureMessage();
    void setNext(ExitCondition next);
    boolean checkAll(Model model);
}