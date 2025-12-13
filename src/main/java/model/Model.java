package model;

import model.entities.*;
import model.arena.*;

import java.util.List;

public class Model {

    //Cria a arena e as suas entidades
    private Arena arena;

    public Model() {
        ArenaLoader loader = new ArenaLoader();
        ArenaFactory factory = new ArenaFactory();

        char[][] map = loader.loadMap("/level1.txt");
        arena = factory.createArena(map);
    }
    //Devolve o q está dentro do level
    public Hero getHero() { return arena.getHero(); }
    public Position getExit() { return arena.getExit(); }
    public char[][] getMap() { return arena.getMap(); }

    public List<Enemy> getEnemies() { return arena.getEnemies(); }
    public List<Coins> getCoins() { return arena.getCoins(); }

    //Movimento do herói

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

    //Limites
    private boolean canMove(Position p) {
        char[][] map = arena.getMap();
        int x = p.getX(), y = p.getY();

        if (x < 0 || y < 0 || y >= map.length || x >= map[0].length)
            return false;

        return map[y][x] != '#';
    }

    //Coletar moedas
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


    //Colisão com inimigo
    private void checkEnemyCollision() {
        for (Enemy e : arena.getEnemies()) {
            if (arena.getHero().getPosition().equals(e.getPosition())) {
                heroDies();
                break;
            }
        }
    }

    //Chamado quando colide com inimigo
    private void heroDies() {
        arena.getHero().setPosition(null);
    }


    public boolean hasWon() {
        if (arena.getHero().getPosition() == null) return false;
        return arena.getHero().getPosition().equals(arena.getExit());
    }
    public boolean isGameOver() {
        return arena.getHero().getPosition() == null;
    }
}







