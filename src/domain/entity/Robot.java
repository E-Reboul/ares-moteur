package domain.entity;

import domain.behavior.Damageable;
import domain.behavior.Movable;

class Robot extends Element implements Movable, Damageable {

    private int hp;
    private final int hpMax;
    private int energy;
    private double direction;
    private double vision;
    private double range;
    private Cargo cargo;
    private int energyMax;

    Robot(int id, int x, int y, Color color, int hp, int energy, double vision, double range, Cargo cargo, int energyMax) {
        super(id, x, y, color);
        this.hp = hp;
        this.hpMax = hp;
        this.energy = energy;
        this.vision = vision;
        this.range = range;
        this.cargo = cargo;
        this.energyMax = energyMax;
    }

    public int getHp() {
        return hp;
    }

    public int getHpMax() {
        return hpMax;
    }

    public void setDirection(double direction) {
        this.direction = direction;
    }

    public double getDirection() {
        return direction;
    }

    @Override
    public boolean canMove(double distance) {
        if (distance > 0 && !isDestroyed()) {
            return true;
        }
        return false;
    }

    @Override
    public void move(double distance) {
        if (!canMove(distance)) return;
        double angle = Math.toRadians(direction);
        double dx = distance * Math.cos(angle);
        double dy = distance * Math.sin(angle);
        setPositions(getX() + dx, getY() + dy);
    }

    public void takeDamage(int amount) {
        if (amount <= 0) return;
        hp -= amount;
        if (hp < 0) {
            hp = 0;
        }
    }

    public boolean isDestroyed() {
        return hp <= 0;
    }

    public int getEnergy(){
        return  energy;
    }

    public void recoverEnergy(int amount) {
        if (amount <= 0) return;
        energy += Math.min(amount, energyMax - energy);
    }

    public void recoverHp(int amount) {
        if (amount <= 0 || isDestroyed()) return;
        hp += Math.min(amount, hpMax - hp);
    }


    public boolean spendEnergy(int amount) {
        if (amount < 0 || amount > energy) return false;
        energy -= amount;
        return true;
    }

    public void deposit(Team team) {
        Base base = team.getBase();
        if (isDestroyed() || cargo == null || base == null || !team.contains(this)) return;
        if (base.isTouched(getX(), getY())) {
            cargo.deliverTo(base);
        }
    }

}
