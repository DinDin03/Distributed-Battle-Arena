package com.battlearena.shared.models;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest{
    private Player testPlayer;
    private Position startPosition;

    @BeforeEach
    void setup(){
        startPosition = Position.create(5,5);
        testPlayer = Player.create("testPlayer", startPosition);
    }

    @Test
    @DisplayName("Should create player with correct initial values")
    void testCreateValidPlayer(){
        Player player = Player.create("Dineth", startPosition);

        assertEquals("Dineth", player.getPlayerId());
    }

    @Test
    @DisplayName("Should throw illegal argument exception when taking negative damage")
    void testTakeNegativeDamage(){
        assertThrows(IllegalArgumentException.class, () -> testPlayer.takeDamage(-10));
    }

    @Test
    @DisplayName("Should throw illegal argument exception for player with null ID")
    void testNullPlayerId(){
        assertThrows(IllegalArgumentException.class, () -> Player.create(null, startPosition));
    }

    @Test
    @DisplayName("Should throw illegal argument exception for plyer with empty ID")
    void testCreatePlayerWithEmptyId(){
        assertThrows(IllegalArgumentException.class, () -> Player.create("", startPosition));
    }

    @Test
    @DisplayName("Should throw illegal argument exception for invalid starting position")
    void testCreatePlayerWithInvalidPosition(){
        assertThrows(IllegalArgumentException.class, () -> Player.create("Dineth", Position.create(-20,20)));
    }

    @Test
    @DisplayName("Should throw illegal argument exception for null starting position")
    void testCreatePlayerWithInvalidPosition(){
        assertThrows(IllegalArgumentException.class, () -> Player.create("Dineth", null));
    }

    @Test
    @DisplayName("Should throw illegal argument exception for moving to invalid position")
    void testMovingPlayerToInvalidPosition(){
        assertThrows(IllegalArgumentException.class, () -> testPlayer.moveTo(-20,10));
    }

    @Test
    @DisplayName("Should throw illegal argument exception for moving to null position")
    void testMovingPlayerToNullPosition(){
        assertThrows(IllegalArgumentException.class, () -> testPlayer.moveTo(null));
    }

    @Test
    @DisplayName("Should be able to move to a normal position")
    void testMovingPlayerToValidPosition(){
        assertEquals(testPlayer.getCurrentPosition(), () -> testPlayer.moveTo(10,10));
    }

    @Test
    @DisplayName("Should be able to take damage")

    




}