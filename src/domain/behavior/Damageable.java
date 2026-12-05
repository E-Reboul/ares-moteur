package domain.behavior;

public interface Damageable {
    void takeDamage(int amount);
    int getHp();
    boolean isDestroyed();
}