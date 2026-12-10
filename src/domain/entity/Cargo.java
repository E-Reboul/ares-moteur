package domain.entity;

import java.util.ArrayList;
import java.util.List;

public class Cargo {

    private static final int MAX_CAPACITY = 3;

    private int capacity;
    private final List<Crystal> crystals;

    Cargo(int capacity) {
        if (capacity < 0 || capacity > MAX_CAPACITY) {
            throw new IllegalArgumentException("capacité max atteinte");
        }
        this.capacity = capacity;
        this.crystals = new ArrayList<>();
    }

    public boolean addCrystal(Crystal crystal) {
        if (crystals.size() >= capacity) {
            return false;
        }
        crystals.add(crystal);
        return true;
    }

    void deliverTo(Base base) {
        List<Crystal> leftovers = base.storeIn(crystals);
        crystals.clear();
        crystals.addAll(leftovers);
    }

    public List<Crystal> getCrystals() {
        return new ArrayList<>(crystals);
    }
}
