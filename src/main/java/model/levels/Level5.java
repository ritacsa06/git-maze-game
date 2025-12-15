package model.levels;

import model.conditions.CollectAllCoinsCondition;
import model.conditions.ExitCondition;
import model.riddle.Riddle;

public class Level5 implements LevelStrategy {
    @Override
    public String getMapPath() { return "/level5.txt"; }

    @Override
    public ExitCondition getExitConditions() {
        return new CollectAllCoinsCondition();
    }

    @Override
    public Riddle getRiddle() {
        return new Riddle("Que comando junta alterações de     outra branch na branch atual?", "git merge");
    }

    @Override
    public int getLevelNumber() { return 5; }
}
