package model;

import model.entities.Coins;
import model.entities.Enemy;
import model.entities.Hero;
import model.entities.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ModelTest {

    private Model model;

    @BeforeEach
    public void setUp() {
        model = new Model();
    }



    @Test
    public void testModelInitialization() {
        assertNotNull(model.getHero());
        assertNotNull(model.getMap());
        assertNotNull(model.getExit());
        assertNotNull(model.getEnemies());
        assertNotNull(model.getCoins());
    }

    @Test
    public void testHeroMovement() {
        Hero hero = model.getHero();
        Position initialPos = hero.getPosition();

        model.moveHeroUp();
        model.moveHeroDown();
        model.moveHeroLeft();
        model.moveHeroRight();

        assertNotNull(hero.getPosition());
    }

    @Test
    public void testHeroDiesOnEnemyCollision() {
        Hero hero = model.getHero();
        Position heroPos = hero.getPosition();

        model.getEnemies().clear();
        model.getEnemies().add(new Enemy(heroPos.right()));

        model.moveHeroRight();

        assertNull(hero.getPosition());
    }

    @Test
    public void testHeroCollectsCoins() {
        Hero hero = model.getHero();
        Position heroPos = hero.getPosition();

        model.getCoins().clear();
        model.getCoins().add(new Coins(heroPos.right()));

        int initialCoins = hero.getCoins_sum();

        model.moveHeroRight();

        assertEquals(initialCoins + 1, hero.getCoins_sum());
        assertTrue(model.getCoins().isEmpty());
    }

    @Test
    public void testHeroCollectsMultipleCoins() {
        Hero hero = model.getHero();
        Position heroPos = hero.getPosition();

        model.getCoins().clear();
        model.getCoins().add(new Coins(heroPos.right()));
        model.getCoins().add(new Coins(heroPos.right().right()));

        int initialCoins = hero.getCoins_sum();

        model.moveHeroRight();
        assertEquals(initialCoins + 1, hero.getCoins_sum());

        model.moveHeroRight();
        assertEquals(initialCoins + 2, hero.getCoins_sum());
    }

    @Test
    public void testVictoryCondition() {
        Hero hero = model.getHero();

        assertFalse(model.hasWon());

        hero.setPosition(model.getExit());
        assertTrue(model.hasWon());
    }

    @Test
    public void testCannotMoveOutOfBounds() {
        Hero hero = model.getHero();
        hero.setPosition(new Position(0, 0));

        model.moveHeroUp();
        assertNotNull(hero.getPosition());

        model.moveHeroLeft();
        assertNotNull(hero.getPosition());
    }

    @Test
    public void testCannotMoveThroughWalls() {
        Hero hero = model.getHero();
        char[][] map = model.getMap();

        // Encontra parede e testar
        for (int y = 0; y < map.length; y++) {
            for (int x = 0; x < map[y].length; x++) {
                if (map[y][x] == '#' && x > 0 && map[y][x-1] != '#') {
                    hero.setPosition(new Position(x - 1, y));
                    Position beforeMove = hero.getPosition();

                    model.moveHeroRight();
                    assertEquals(beforeMove, hero.getPosition());
                    return;
                }
            }
        }
    }
}

