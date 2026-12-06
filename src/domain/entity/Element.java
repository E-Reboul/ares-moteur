package domain.entity;

class Element {

    private double id;
    private double x;
    private double y;
    private Color color;

    Element(double id, double x, double y, Color color) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.color = color;
    }

    public double getId() {
        return this.id;
    }
    
    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    protected void setPositions(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Color getColor() {
        return this.color;
    }
}
