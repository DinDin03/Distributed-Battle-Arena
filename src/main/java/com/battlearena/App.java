package com.battlearena;

import com.battlearena.shared.events.MoveEvent;
import com.battlearena.shared.models.Player;
import com.battlearena.shared.models.Position;

public class App {
    public static void main(String[] args) {
        Position from = Position.create(2, 3);
        Position to = Position.create(3, 3);

        MoveEvent moveEvent = new MoveEvent("player1", 5L, from, to);

        System.out.println("Event: " + moveEvent);
        System.out.println("Event Type: " + moveEvent.getEventType());
        System.out.println("Player: " + moveEvent.getPlayerId());
        System.out.println("Timestamp: " + moveEvent.getLamportTime());
        System.out.println("From: " + moveEvent.getFromPosition());
        System.out.println("To: " + moveEvent.getToPosition());
        System.out.println("JSON Data: " + moveEvent.getEventData());

        MoveEvent laterEvent = new MoveEvent("player2", 10L,
                Position.create(5, 5), Position.create(6, 6));

        System.out.println("\nEvent Ordering Test:");
        System.out.println("Earlier event < Later event: " + (moveEvent.compareTo(laterEvent) < 0));

        Player player = Player.create("john", Position.create(5, 5));
        System.out.println("Created: " + player);

        // Test movement
        Player moved = player.moveTo(Position.create(6, 5));
        System.out.println("Moved: " + moved);

        // Test damage
        Player damaged = player.takeDamage(30);
        System.out.println("Damaged: " + damaged);

        // Test fatal damage
        Player killed = player.takeDamage(150);
        System.out.println("Killed: " + killed);

        // Test healing
        Player healed = damaged.heal(20);
        System.out.println("Healed: " + healed);

        // Test immutability
        System.out.println("Original unchanged: " + player);
    }
}
