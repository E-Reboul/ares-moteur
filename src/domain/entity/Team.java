package domain.entity;

class Team {
    
    private int id;
    private int score;
    private Robot[] robots;
    private Color color;
    private final Base base;

    Team(int id, Robot[] robots, Color color, Base base) {
        this.id = id;
        this.score = 0;
        this.robots = robots;
        this.color = color;
        this.base = base;
    }

    public Base getBase() {
        return base;
    }

    public boolean contains(Robot robot) {
        for (Robot r : robots) {
            if (r == robot) return true;
        }
        return false;
    }

    public int getId() {
        return id;
    }

    public int getScore() {
        return score;
    }

    public Robot[] getRobots() {
        return robots;
    }

    public Color getColor() {
        return color;
    }
} 
