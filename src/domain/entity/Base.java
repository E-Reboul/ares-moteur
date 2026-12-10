package domain.entity;

import java.util.ArrayList;
import java.util.List;

public class Base {

    private final List<Crystal> crystals;
    private final double x;
    private final double y;
    private final double width;
    private final double height;

    Base(double x, double y, double width, double height) {
        this.crystals = new ArrayList<>();
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public boolean isTouched(double robotX, double robotY) {
        if (robotX >= x && robotX < x + width && robotY >= y && robotY < y + height) {
            return true;
        }
        return false;
    }

    void storeIn(List<Crystal> incoming) {
        crystals.addAll(incoming);
    }

    public int getAmountCrystals() {
        return crystals.size();
    }
}
