package model;

public class Hero extends Entity {
    public Hero(Position position) {
        super(position);
    }
    public Position moveUp(){
        return position.up();
    }
    public Position moveDown(){
        return position.down();
    }
    public Position moveLeft(){
        return position.left();
    }
    public Position moveRight(){
        return position.right();
    }
}
