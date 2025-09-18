package com.battlearena.shared.events;
import com.battlearena.shared.models.Position;
import com.google.gson.JsonObject;
import lombok.Getter;

@Getter
public class MoveEvent extends GameEvent{
    private final Position fromPosition;
    private final Position toPosition;

    public MoveEvent(String playerId, long lamportTime, Position fromPosition,
                     Position toPosition){
        super(playerId, lamportTime, "MOVE", createEventData(fromPosition, toPosition));

        if(fromPosition.equals(toPosition)){
            throw new IllegalArgumentException("Positions can not be the same");
        }

        this.fromPosition = fromPosition;
        this.toPosition = toPosition;
    }

    private static JsonObject createEventData(Position fromPosition, Position toPosition){
        JsonObject moveObject = new JsonObject();

        JsonObject fromJson = new JsonObject();
        fromJson.addProperty("x", fromPosition.getXPosition());
        fromJson.addProperty("y", fromPosition.getYPosition());

        JsonObject toJson = new JsonObject();
        toJson.addProperty("x", toPosition.getXPosition());
        toJson.addProperty("y", toPosition.getYPosition());

        moveObject.add("from", fromJson);
        moveObject.add("to", toJson);

        return moveObject;
    }
}
