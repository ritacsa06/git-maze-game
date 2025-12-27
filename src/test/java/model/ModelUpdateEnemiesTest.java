package model;

import model.arena.Arena;
import model.entities.Enemy;
import model.entities.Position;
import model.strategy.EnemyMovement;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ModelUpdateEnemiesTest {

    @Test
    void updateEnemies_usesStrategyAndUpdatesPosition() {
        Model model = new Model();
        if (model.getEnemies().isEmpty()) fail("Este teste assume que há enemies no level");

        Enemy e = model.getEnemies().get(0);
        Position start = e.getPosition();


        EnemyMovement goRight = (enemy, arena) ->
                new Position(enemy.getPosition().getX() + 1, enemy.getPosition().getY());

        e.setMovementStrategy(goRight);

        model.updateEnemies();



        Position expected = new Position(start.getX() + 1, start.getY());
        assertEquals(expected, e.getPosition());
    }
}
