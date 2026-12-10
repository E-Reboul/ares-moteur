package domain.entity;

import domain.behavior.Damageable;
import domain.behavior.Movable;

class Robot extends Element implements Movable, Damageable {

    private int hp;
    private final int hpMax;
    private int energy;
    private int energyMax;
    private double direction;
    private double vision;
    private double range;
    private Cargo cargo;

    Robot(int id, double x, double y, Color color, int hp, int energy, double vision, double range, Cargo cargo, int energyMax) {
        super(id, x, y, color);
        this.hp = hp;
        this.hpMax = hp;
        this.energy = energy;
        this.energyMax = energyMax;
        this.direction = 0;
        this.vision = vision;
        this.range = range;
        this.cargo = cargo;
    }

    public void setDirection(double direction) {
        double normalized = direction % 360;
        this.direction = normalized < 0 ? normalized + 360 : normalized;
    }

    @Override
    public boolean canMove(double distance) {
        return distance > 0 && !this.isDestroyed();
    }

    @Override
    public void move(double distance) {
        if (!this.canMove(distance)) return;

        double radians = Math.toRadians(this.direction);
        double newX = this.getX() + Math.cos(radians) * distance;
        double newY = this.getY() + Math.sin(radians) * distance;
        this.setPosition(newX, newY);
    }

    public boolean isInRange(Element target) {
        return this.distanceTo(target) <= this.range;
    }

    public boolean onBase(Base base) {
        return base != null && base.isTouched(this.getX(), this.getY());
    }

    public boolean mine(Crystal crystal) {
        if (this.cargo == null || crystal == null) return false;

        return this.cargo.addCrystal(crystal);
    }

    public boolean deposit(Base base) {
        if (this.cargo == null || !this.onBase(base)) return false;

        this.cargo.deliverTo(base);
        return true;
    }

    public boolean deposit(Team team) {
        if (this.isDestroyed() || team == null || !team.contains(this)) return false;

        return this.deposit(team.getBase());
    }

    @Override
    public void takeDamage(int amount) {
        if (amount <= 0) return;

        this.hp = Math.max(0, this.hp - amount);
    }

    public void repair(int amount) {
        if (amount <= 0 || this.isDestroyed()) return;

        this.hp = Math.min(this.hpMax, this.hp + amount);
    }

    @Override
    public boolean isDestroyed() {
        return this.hp <= 0;
    }

    public boolean hasEnergy(int amount) {
        return this.energy >= amount;
    }

    public boolean spendEnergy(int amount) {
        if (amount < 0 || !this.hasEnergy(amount)) return false;

        this.energy -= amount;
        return true;
    }

    public void recoverEnergy(int amount) {
        if (amount <= 0) return;

        this.energy = Math.min(this.energyMax, this.energy + amount);
    }

    @Override
    public int getHp() {
        return this.hp;
    }

    public int getHpMax() {
        return this.hpMax;
    }

    public int getEnergy() {
        return this.energy;
    }

    public int getEnergyMax() {
        return this.energyMax;
    }

    public double getDirection() {
        return this.direction;
    }

    public double getVision() {
        return this.vision;
    }

    public double getRange() {
        return this.range;
    }

    public Cargo getCargo() {
        return this.cargo;
    }
}
