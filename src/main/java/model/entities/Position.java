package model.entities;

public class Position {
    private final int x;
    private final int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    // Helpers para movimento
    public Position up()    { return new Position(x, y - 1); }
    public Position down()  { return new Position(x, y + 1); }
    public Position left()  { return new Position(x - 1, y); }
    public Position right() { return new Position(x + 1, y); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position)) return false;
        Position p = (Position) o;
        return x == p.x && y == p.y;
    }

    @Override
    public int hashCode() {
        return 31 * x + y;
    }
}
