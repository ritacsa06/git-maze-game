package model.conditions;

import model.Model;
public class CollectAllCoinsCondition extends AbstractExitCondition {

    @Override
    public boolean canExit(Model model) {
        return model.getCoins().isEmpty();
    }

    @Override
    public String getFailureMessage() {
        return "You still have coins to collect!";
    }
}
