package model.entities;
import model.strategy.EnemyMovement;

public class Enemy extends Entity {



    public Enemy(Position position, EnemyMovement strategy) {
        super(position);
        this.movementStrategy = strategy;
    }
    private EnemyMovement movementStrategy;

    public EnemyMovement getMovementStrategy() {
        return movementStrategy;
    }

    public void setMovementStrategy(EnemyMovement strategy) {
        this.movementStrategy = strategy;
    }


}
