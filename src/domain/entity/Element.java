package domain.entity;

class Element {

    private int id;
    private double x;
    private double y;
    private Color color;

    Element(int id, double x, double y, Color color) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.color = color;
    }

    public int getId() {
        return this.id;
    }
    
    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public Color getColor() {
        return this.color;
    }

    protected void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distanceTo(Element other) {
        return Math.hypot(other.getX() - this.x, other.getY() - this.y);
    }
}