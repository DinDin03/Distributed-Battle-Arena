package com.battlearena.shared.models;
import lombok.*;

@Getter
@ToString
@EqualsAndHashCode
public class Position {
    private static final int GRID_SIZE = 20;
    private final int xPosition;
    private final int yPosition;

    private Position(int xPosition, int yPosition){
        this.xPosition = xPosition;
        this.yPosition = yPosition;
    }

    public static Position create(int x, int y){
        if(!isValidCoordinate(x,y)){
            throw new IllegalArgumentException(
                    String.format("Invalid position: (%d,%d). Must be between 0-%d",
                            x, y, GRID_SIZE - 1));
        }
        return new Position(x,y);
    }

    public static boolean isValidCoordinate(int x, int y) {
        return x >= 0 && x < GRID_SIZE && y >= 0 && y < GRID_SIZE;
    }
}
