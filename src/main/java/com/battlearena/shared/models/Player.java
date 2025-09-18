package com.battlearena.shared.models;
import lombok.*;

@Getter
@ToString
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@EqualsAndHashCode
public class Player {
    private static final int MAX_HEALTH = 100;
    private static final int MIN_HEALTH = 0;

    private final String playerId;
    private final Position currentPosition;
    private final int health;
    private final boolean isAlive;

    public static Player create(String playerId, Position startPosition) {
        if (playerId == null || playerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Player ID cannot be null or empty");
        }
        if (startPosition == null) {
            throw new IllegalArgumentException("Start position cannot be null");
        }

        return new Player(playerId, startPosition, MAX_HEALTH, true);
    }

    public Player moveTo(Position toPosition) {
        return new Player(this.playerId, toPosition, this.health, this.isAlive);
    }

    public Player takeDamage(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException("Damage cannot be negative");
        }

        int newHealth = Math.max(MIN_HEALTH, this.health - damage);

        boolean newIsAlive = newHealth > MIN_HEALTH;

        return new Player(this.playerId, this.currentPosition, newHealth, newIsAlive);
    }

    public Player heal(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Heal amount cannot be negative");
        }

        if (!this.isAlive) {
            throw new IllegalStateException("Cannot heal dead players");
        }


        int newHealth = Math.min(MAX_HEALTH, this.health + amount);
        boolean newIsAlive = newHealth > MIN_HEALTH;

        return new Player(this.playerId, this.currentPosition, newHealth, newIsAlive);
    }

}
