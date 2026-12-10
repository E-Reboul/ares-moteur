package domain.entity;

public class Crystal extends Element {
    private final int size;

    Crystal(double id, double x, double y, Color color, int size) {
        super(id, x, y, color);
        this.size = size;
    }

    public int getSize() {
        return size;
    }
}
