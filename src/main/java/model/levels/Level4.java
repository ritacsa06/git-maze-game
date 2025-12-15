package model.levels;

import model.conditions.CollectAllCoinsCondition;
import model.conditions.ExitCondition;
import model.riddle.Riddle;

public class Level4 implements LevelStrategy {
    @Override
    public String getMapPath() { return "/level4.txt"; }

    @Override
    public ExitCondition getExitConditions() {
        return new CollectAllCoinsCondition();
    }

    @Override
    public Riddle getRiddle() {
        return new Riddle("Que comando envia commits locais    para o repositório remoto?", "git push");
    }

    @Override
    public int getLevelNumber() { return 4; }
}
