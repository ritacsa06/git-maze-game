package model.entities;

public class Hero extends Entity {
    private int coins_sum=0;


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

    public void catching_coins(){ coins_sum++;}
    public int getCoins_sum(){return coins_sum;}
}
