package model.strategy;

import model.entities.Position;
import model.entities.Enemy;
import model.arena.Arena;

public interface EnemyMovement {
    Position getNextPosition(Enemy enemy, Arena arena);
}