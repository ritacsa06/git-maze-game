package model.arena;

import model.entities.*;
import java.util.*;

public class Arena{

    //Guarda informações sobre elementos da arena

    private char[][] map;
    private Hero hero;
    private Position exit;
    private List<Enemy> enemies = new ArrayList<>();
    private List<Coins> coins = new ArrayList<>();

    public Arena(char[][] map) {
        this.map = map;
    }

    public char[][] getMap() { return map; }
    public Hero getHero() { return hero; }
    public void setHero(Hero hero) { this.hero = hero; }
    public Position getExit() { return exit; }
    public void setExit(Position exit) { this.exit = exit; }
    public List<Enemy> getEnemies() { return enemies; }
    public List<Coins> getCoins() { return coins; }
}
