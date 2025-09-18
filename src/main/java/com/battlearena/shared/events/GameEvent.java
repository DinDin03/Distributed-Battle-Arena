package com.battlearena.shared.events;
import com.google.gson.JsonObject;
import lombok.Getter;
import lombok.ToString;

@ToString
@Getter
public abstract class GameEvent implements Comparable<GameEvent> {

    private final String playerId;
    private final long lamportTime;
    private final String eventType;
    private final JsonObject eventData;

    protected GameEvent(String playerId, long lamportTime, String  eventType, JsonObject eventData){
        this.playerId = playerId;
        this.lamportTime = lamportTime;
        this.eventData = eventData;
        this.eventType = eventType;
    }

    @Override
    public int compareTo(GameEvent other){
        return Long.compare(this.lamportTime, other.lamportTime);
    }
}
