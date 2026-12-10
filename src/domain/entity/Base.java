package domain.entity;

import java.util.ArrayList;
import java.util.List;

public class Base extends Element {

    private final List<Crystal> crystals;
    private final int capacity;
    private final double radius;

    public Base(int id, double x, double y, Color color, int capacity, double radius) {
        super(id, x, y, color);
        this.crystals = new ArrayList<>();
        this.capacity = capacity;
        this.radius = radius;
    }

    public boolean isTouched(double x, double y) {
        double dx = x - this.getX();
        double dy = y - this.getY();
        return dx * dx + dy * dy <= this.radius * this.radius;
    }

    List<Crystal> storeIn(List<Crystal> incoming) {
        int freeSpace = Math.max(0, this.capacity - this.crystals.size());
        int toStore = Math.min(freeSpace, incoming.size());

        this.crystals.addAll(incoming.subList(0, toStore));

        return new ArrayList<>(incoming.subList(toStore, incoming.size()));
    }

    public boolean isFull() {
        return this.crystals.size() >= this.capacity;
    }

    public int getAmountCrystals() {
        return this.crystals.size();
    }

    public double getRadius() {
        return this.radius;
    }
}
