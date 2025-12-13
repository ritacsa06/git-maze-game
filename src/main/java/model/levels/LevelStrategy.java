package model.levels;

import model.conditions.ExitCondition;
import model.riddle.Riddle;

public interface LevelStrategy {
    String getMapPath();
    ExitCondition getExitConditions();
    Riddle getRiddle();
    int getLevelNumber();
}