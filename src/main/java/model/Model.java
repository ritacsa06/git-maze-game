package model;

import model.entities.*;
import model.arena.*;

import java.util.List;

public class Model {

    private Arena arena;

    public Model() {
        ArenaLoader loader = new ArenaLoader();
        ArenaFactory factory = new ArenaFactory();

        char[][] map = loader.loadMap("/level1.txt");
        arena = factory.createArena(map);

    }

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
        }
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
