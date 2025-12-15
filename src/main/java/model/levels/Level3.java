package model.levels;

import model.conditions.CollectAllCoinsCondition;
import model.conditions.ExitCondition;
import model.riddle.Riddle;

public class Level3 implements LevelStrategy {
    @Override
    public String getMapPath() { return "/level3.txt"; }

    @Override
    public ExitCondition getExitConditions() {
        return new CollectAllCoinsCondition();
    }

    @Override
    public Riddle getRiddle() {
        return new Riddle("Que comando mostra o estado atual do repositório?", "git status");
    }

    @Override
    public int getLevelNumber() { return 3; }
}
