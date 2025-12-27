package model;

import model.entities.Coins;
import model.entities.Enemy;
import model.entities.Hero;
import model.entities.Position;
import model.strategy.EnemyMovement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ModelTest {

    private Model model;

    // strategy dummy determinística (não mexe)
    private final EnemyMovement DUMMY_STRATEGY = (enemy, arena) -> enemy.getPosition();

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

    // ✅ Melhor que o teu antigo "movement": garante que se houver célula walkable adjacente, ele mexe
    @Test
    public void testHeroMovement_changesPositionWhenWalkable() {
        Hero hero = model.getHero();
        Position start = hero.getPosition();

        Position up = start.up();
        Position down = start.down();
        Position left = start.left();
        Position right = start.right();

        if (isWalkable(up)) {
            model.moveHeroUp();
            assertNotEquals(start, hero.getPosition());
            return;
        }
        if (isWalkable(down)) {
            model.moveHeroDown();
            assertNotEquals(start, hero.getPosition());
            return;
        }
        if (isWalkable(left)) {
            model.moveHeroLeft();
            assertNotEquals(start, hero.getPosition());
            return;
        }
        if (isWalkable(right)) {
            model.moveHeroRight();
            assertNotEquals(start, hero.getPosition());
            return;
        }

        fail("Hero não tem nenhum vizinho walkable para testar movimento");
    }

    // ✅ Corrigido: Enemy agora precisa de (Position, EnemyMovement)
    @Test
    public void testHeroDiesOnEnemyCollision() {
        Hero hero = model.getHero();
        Position heroPos = hero.getPosition();

        model.getEnemies().clear();
        model.getEnemies().add(new Enemy(heroPos.right(), DUMMY_STRATEGY));

        model.moveHeroRight();

        assertTrue(model.isGameOver());
        assertNull(hero.getPosition());
    }

    @Test
    public void testHeroCollectsCoins() {
        Hero hero = model.getHero();
        Position heroPos = hero.getPosition();

        model.getCoins().clear();
        model.getCoins().add(new Coins(heroPos.right()));

        int initialCoins = hero.getCoins_sum();
        int initialCollected = model.getCoinsCollected();

        model.moveHeroRight();

        assertEquals(initialCoins + 1, hero.getCoins_sum());
        assertEquals(initialCollected + 1, model.getCoinsCollected());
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

    // ✅ Corrigido: hasWon() exige exit + allCoinsCollected + riddleCondition.canExit()
    @Test
    public void testVictoryCondition_requiresExitAndAllCoinsAndRiddleSolved() {
        Hero hero = model.getHero();

        assertFalse(model.hasWon());

        // 1) Só na exit não chega (ainda há coins / riddle por resolver)
        hero.setPosition(model.getExit());
        assertFalse(model.hasWon());

        // 2) Remove coins (simula que apanhou todas)
        model.getCoins().clear();
        assertTrue(model.allCoinsCollected());

        // 3) Marca riddle como resolvido (sem precisar saber a resposta)
        // (isto assume que RiddleCondition.solve() é público, como no teu Model)
        model.getRiddleCondition().solve();

        // 4) Agora sim: exit + coins + riddle
        hero.setPosition(model.getExit());
        assertTrue(model.hasWon());
    }

    @Test
    public void testCannotMoveOutOfBounds() {
        Hero hero = model.getHero();
        hero.setPosition(new Position(0, 0));

        Position before = hero.getPosition();
        model.moveHeroUp();
        assertEquals(before, hero.getPosition());

        before = hero.getPosition();
        model.moveHeroLeft();
        assertEquals(before, hero.getPosition());
    }

    @Test
    public void testCannotMoveThroughWalls() {
        Hero hero = model.getHero();
        char[][] map = model.getMap();

        // procura uma parede com uma célula walkable à esquerda e tenta entrar na parede pela direita
        for (int y = 0; y < map.length; y++) {
            for (int x = 1; x < map[y].length; x++) { // x começa em 1 para poder ver x-1
                if (map[y][x] == '#' && map[y][x - 1] != '#') {
                    hero.setPosition(new Position(x - 1, y));
                    Position beforeMove = hero.getPosition();

                    model.moveHeroRight();
                    assertEquals(beforeMove, hero.getPosition());
                    return;
                }
            }
        }

        fail("Não encontrei um cenário de parede adequado no mapa para testar");
    }

    // ✅ Extra muito bom (curto): se estiver game over, não se mexe
    @Test
    public void testGameOverStopsMovement() {
        Hero hero = model.getHero();
        Position start = hero.getPosition();

        // mata o hero
        hero.setPosition(null);
        assertTrue(model.isGameOver());

        // tenta mexer: deve continuar null
        model.moveHeroRight();
        assertNull(hero.getPosition());

        // (se quiseres, também podes garantir que não muda coins, etc.)
    }

    // helper: walkable = dentro do mapa e não é parede
    private boolean isWalkable(Position p) {
        char[][] map = model.getMap();
        int x = p.getX(), y = p.getY();
        if (x < 0 || y < 0 || y >= map.length || x >= map[0].length) return false;
        return map[y][x] != '#';
    }
}
