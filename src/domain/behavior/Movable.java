package domain.behavior;

public interface Movable {
    boolean canMove(double distance);
    void move(double distance);
}
