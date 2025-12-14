package model;

import model.arena.*;
import model.conditions.ExitCondition;
import model.conditions.RiddleCondition;
import model.entities.*;
import model.levels.Level1;
import model.levels.LevelStrategy;
import model.riddle.Riddle;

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

        // ✅ GARANTE que existe riddleCondition (sem depender de ExitCondition ser "direta")
        this.riddleCondition = new RiddleCondition(level.getRiddle());
    }


    // (simples; se tiveres condições compostas, depois melhoramos)
    private RiddleCondition findRiddleCondition(ExitCondition condition) {
        return (condition instanceof RiddleCondition rc) ? rc : null;
    }

    // --- getters ---
    public Hero getHero() { return arena.getHero(); }
    public Position getExit() { return arena.getExit(); }
    public char[][] getMap() { return arena.getMap(); }
    public List<Enemy> getEnemies() { return arena.getEnemies(); }
    public List<Coins> getCoins() { return arena.getCoins(); }
    public Riddle getCurrentRiddle() { return currentLevel.getRiddle(); }
    public RiddleCondition getRiddleCondition() { return riddleCondition; }

    // --- movement ---
    public void moveHeroUp()    { tryMove(arena.getHero().moveUp()); }
    public void moveHeroDown()  { tryMove(arena.getHero().moveDown()); }
    public void moveHeroLeft()  { tryMove(arena.getHero().moveLeft()); }
    public void moveHeroRight() { tryMove(arena.getHero().moveRight()); }

    private void tryMove(Position next) {
        if (canMove(next)) {
            arena.getHero().setPosition(next);
            checkCoins();
            checkEnemyCollision();
        }
    }

    private boolean canMove(Position p) {
        char[][] map = arena.getMap();
        int x = p.getX(), y = p.getY();
        if (x < 0 || y < 0 || y >= map.length || x >= map[0].length) return false;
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
        Position hp = arena.getHero().getPosition();
        if (hp == null) return;

        for (Enemy e : arena.getEnemies()) {
            if (hp.equals(e.getPosition())) {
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

    public boolean allCoinsCollected() {
        return arena.getCoins().isEmpty();
    }

    public boolean isAtExit() {
        Position heroPos = arena.getHero().getPosition();
        return heroPos != null && heroPos.equals(arena.getExit());
    }

    // riddle: tenta responder; se acertar marca como resolvida
    public boolean answerRiddle(String answer) {
        if (currentLevel.getRiddle().checkAnswer(answer)) {
            if (riddleCondition != null) riddleCondition.solve();
            return true;
        }
        return false;
    }
    public boolean hasWon() {
        // vitória = estar na saída + ter apanhado todas as moedas + (se houver) riddle resolvida
        if (!isAtExit()) return false;
        if (!allCoinsCollected()) return false;

        if (riddleCondition != null) {
            return riddleCondition.canExit(this);
        }
        return true;
    }


    // inimigos
    public void updateEnemies() {
        for (Enemy enemy : arena.getEnemies()) {
            if (enemy.getMovementStrategy() != null) {
                Position nextPos = enemy.getMovementStrategy().getNextPosition(enemy, arena);
                enemy.setPosition(nextPos);
            }
        }
        checkEnemyCollision();
    }
}
