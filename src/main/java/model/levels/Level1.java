package model.levels;
import model.conditions.*;
import model.riddle.Riddle;

public class Level1 implements LevelStrategy {
    private RiddleCondition riddleCondition;

    @Override
    public String getMapPath() {
        return "/level1.txt";
    }

    @Override
    public ExitCondition getExitConditions() {
        CollectAllCoinsCondition coinsCondition = new CollectAllCoinsCondition();
        riddleCondition = new RiddleCondition(getRiddle());

        coinsCondition.setNext(riddleCondition);

        return coinsCondition;
    }

    @Override
    public Riddle getRiddle() {
        return new Riddle(
                "Que comando do git me permite criar e mudar de branch ao mesmo tempo?",
                "git checkout -b"
        );
    }

    public RiddleCondition getRiddleCondition() {
        return riddleCondition;
    }

    @Override
    public int getLevelNumber() {
        return 1;
    }
}