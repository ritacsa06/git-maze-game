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

    // ✅ contador de moedas por nível (para HUD)
    private int coinsCollected = 0;
    private int coinsTotal = 0;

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

        // garante riddleCondition
        this.riddleCondition = new RiddleCondition(level.getRiddle());

        // ✅ reset contador por nível
        this.coinsCollected = 0;
        this.coinsTotal = arena.getCoins().size();
    }

    // --- getters ---
    public Hero getHero() { return arena.getHero(); }
    public Position getExit() { return arena.getExit(); }
    public char[][] getMap() { return arena.getMap(); }
    public List<Enemy> getEnemies() { return arena.getEnemies(); }
    public List<Coins> getCoins() { return arena.getCoins(); }
    public Riddle getCurrentRiddle() { return currentLevel.getRiddle(); }
    public RiddleCondition getRiddleCondition() { return riddleCondition; }

    // ✅ HUD getters
    public int getCoinsCollected() { return coinsCollected; }
    public int getCoinsTotal() { return coinsTotal; }
    public int getLevelNumber() { return currentLevel.getLevelNumber(); }

    // --- movement ---
    public void moveHeroUp()    { tryMove(arena.getHero().moveUp()); }
    public void moveHeroDown()  { tryMove(arena.getHero().moveDown()); }
    public void moveHeroLeft()  { tryMove(arena.getHero().moveLeft()); }
    public void moveHeroRight() { tryMove(arena.getHero().moveRight()); }

    private void tryMove(Position next) {
        if (isGameOver()) return; // não mexe se já morreu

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
                coinsCollected++; // ✅ incrementa
                return true;
            }
            return false;
        });
    }

    private void checkEnemyCollision() {
        Hero hero = arena.getHero();
        if (hero == null) return;

        Position hp = hero.getPosition();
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
        if (!isAtExit()) return false;
        if (!allCoinsCollected()) return false;

        if (riddleCondition != null) {
            return riddleCondition.canExit(this);
        }
        return true;
    }

    // inimigos
    public void updateEnemies() {
        if (isGameOver()) return;

        for (Enemy enemy : arena.getEnemies()) {
            if (enemy.getMovementStrategy() != null) {
                Position nextPos = enemy.getMovementStrategy().getNextPosition(enemy, arena);
                enemy.setPosition(nextPos);
            }
        }
        checkEnemyCollision();
    }
}
