package model.levels;

import model.conditions.CollectAllCoinsCondition;
import model.conditions.ExitCondition;
import model.riddle.Riddle;

public class Level2 implements LevelStrategy {
    @Override
    public String getMapPath() { return "/level2.txt"; }

    @Override
    public ExitCondition getExitConditions() {
        return new CollectAllCoinsCondition();
    }

    @Override
    public Riddle getRiddle() {
        return new Riddle("Que comando cria um novo repositório Git?", "git init");
    }

    @Override
    public int getLevelNumber() { return 2; }
}
