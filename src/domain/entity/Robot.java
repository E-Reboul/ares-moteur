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
        return this.hp;
    }

    public int getHpMax() {
        return this.hpMax;
    }

    public void setDirection(double direction) {
        this.direction = direction;
    }

    public double getDirection() {
        return this.direction;
    }

    @Override
    public void move(double distance) {
        if (distance <= 0 || isDestroyed()) return;
        double angle = Math.toRadians(this.direction);
        double dx = distance * Math.cos(angle);
        double dy = distance * Math.sin(angle);
        setPositions(getX() + dx, getY() + dy);
    }

    public void takeDamage(int amount) {
        if (amount <= 0) return;
        this.hp -= amount;
        if (this.hp < 0) {
            this.hp = 0;
        }
    }

    public boolean isDestroyed() {
        return this.hp <= 0;
    }

    public int getEnergy(){
        return  this.energy;
    }

    public void recoverEnergy(int amount) {
        if (amount <= 0) return;
        this.energy += Math.min(amount, this.energyMax - this.energy);
    }

    public void recoverHp(int amount) {
        if (amount <= 0 || isDestroyed()) return;
        this.hp += Math.min(amount, this.hpMax - this.hp);
    }


    public boolean spendEnergy(int amount) {
        if (amount < 0 || amount > this.energy) return false;
        this.energy -= amount;
        return true;
    }

}
