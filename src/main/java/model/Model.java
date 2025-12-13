package model;

import model.entities.*;
import model.arena.*;
import model.levels.*;
import model.conditions.*;
import model.riddle.*;

import java.util.List;

public class Model {

    private Arena arena;
    private LevelStrategy currentLevel;
    private ExitCondition exitConditions;
    private RiddleCondition riddleCondition;

    public Model() {
        loadLevel(new Level1());
    }

    public void loadLevel(LevelStrategy level) {
        this.currentLevel = level;

        ArenaLoader loader = new ArenaLoader();
        char[][] map = loader.loadMap(level.getMapPath());

        ArenaFactory factory = new ArenaFactory();
        this.arena = factory.createArena(map);

        this.exitConditions = level.getExitConditions();
        this.riddleCondition = findRiddleCondition(exitConditions);
    }

        char[][] map = loader.loadMap("/level1.txt");
        arena = factory.createArena(map);

    private RiddleCondition findRiddleCondition(ExitCondition condition) {
        if (condition instanceof RiddleCondition) {
            return (RiddleCondition) condition;
        }
        return null;
    }



    //Devolve o q está dentro do level
    public Hero getHero() { return arena.getHero(); }
    public Position getExit() { return arena.getExit(); }
    public char[][] getMap() { return arena.getMap(); }

    public List<Enemy> getEnemies() { return arena.getEnemies(); }
    public List<Coins> getCoins() { return arena.getCoins(); }

    public void moveHeroUp()    { tryMove(arena.getHero().moveUp()); }
    public void moveHeroDown()  { tryMove(arena.getHero().moveDown()); }
    public void moveHeroLeft()  { tryMove(arena.getHero().moveLeft()); }
    public void moveHeroRight() { tryMove(arena.getHero().moveRight()); }

    private void tryMove(Position next) {
        if (canMove(next)) {
            arena.getHero().setPosition(next);
            checkCoins();
            checkEnemyCollision();
            if (next.equals(arena.getExit())) {
                tryExit();
            }
        }
    }
    private void tryExit() {
        // Verifica se tem todas as moedas
        if (!arena.getCoins().isEmpty()) {
            return;
        }

        // Se tem moedas, verifica a charada
        if (exitConditions.checkAll(this)) {
            System.out.println("Nível completo!");
            nextLevel();
        } else {
            // Mostra a charada automaticamente
            showRiddle();
        }}
        private void showRiddle() {
            System.out.println("\n=== RIDDLE ===");
            System.out.println(currentLevel.getRiddle().getQuestion());
            // A resposta será pedida no Controller
        }

    public void nextLevel() {
        int nextLevelNum = currentLevel.getLevelNumber() + 1;

        switch(nextLevelNum) {
            case 2:
                // TODO: Criar Level2Strategy
                // loadLevel(new Level2Strategy());
                System.out.println("Level 2 ainda não implementado!");
                break;
            case 3:
                // TODO: Criar Level3Strategy
                // loadLevel(new Level3Strategy());
                System.out.println("Level 3 ainda não implementado!");
                break;
            default:
                System.out.println("Parabéns! Completaste todos os níveis!");
        }
    }

    public boolean answerRiddle(String answer) {
        // Verificar se a resposta está correta
        if (currentLevel.getRiddle().checkAnswer(answer)) {
            // Marcar a charada como resolvida
            if (riddleCondition != null) {
                riddleCondition.solve();
            }
            return true;
        }
        return false;
    }


public Riddle getCurrentRiddle() {
    return currentLevel.getRiddle();
}

public boolean allCoinsCollected() {
    return arena.getCoins().isEmpty();
}

public boolean isAtExit() {
    Position heroPos = arena.getHero().getPosition();
    if (heroPos == null) return false;
    return heroPos.equals(arena.getExit());
}



    private boolean canMove(Position p) {
        char[][] map = arena.getMap();
        int x = p.getX(), y = p.getY();

        if (x < 0 || y < 0 || y >= map.length || x >= map[0].length)
            return false;

        return map[y][x] != '#';
    }

    private void checkCoins() {
        Hero hero = arena.getHero();
        List<Coins> coins = arena.getCoins();

        coins.removeIf(c -> {
            if (c.getPosition().equals(hero.getPosition())) {
                hero.catching_coins();
                return true;
            }
            return false;
        });
    }

    private void checkEnemyCollision() {
        for (Enemy e : arena.getEnemies()) {
            if (arena.getHero().getPosition().equals(e.getPosition())) {
                heroDies();
                break;
            }
        }
    }

    private void heroDies() {
        arena.getHero().setPosition(null);
    }

    public boolean isGameOver() {
        return arena.getHero().getPosition() == null;
    }
    public RiddleCondition getRiddleCondition() {
        if (currentLevel instanceof Level1) { // para cada levelStrategy que tiver riddle
            return ((Level1) currentLevel).getRiddleCondition();
        }
        return null;
    }

    public boolean hasWon() {
        Position heroPos = arena.getHero().getPosition();
        if (heroPos == null) return false;
        return heroPos.equals(arena.getExit());
    }

    public Arena getArena() {
        return arena;
    }

    public void updateEnemies() {
        for (Enemy enemy : arena.getEnemies()) {
            if (enemy.getMovementStrategy() != null) {
                Position nextPos = enemy.getMovementStrategy()
                        .getNextPosition(enemy, arena);
                enemy.setPosition(nextPos);
            }
        }
        checkEnemyCollision();
    }
}
