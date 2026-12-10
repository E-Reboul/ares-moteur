package domain.entity;

public class Move {
    private final double direction;
    private final double distance;

    Move(double direction, double distance) {
        this.direction = direction;
        this.distance = distance;
    }

    public double getDirection() {
        return direction;
    }

    public double getDistance() {
        return distance;
    }
}
