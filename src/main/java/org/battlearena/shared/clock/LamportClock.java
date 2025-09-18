package org.battlearena.shared.clock;
import java.util.concurrent.atomic.AtomicLong;
import lombok.*;

@ToString
public class LamportClock {
    private final AtomicLong clock;

    public LamportClock() {
        this.clock = new AtomicLong(0);
    }

    public long tick(){
        return clock.incrementAndGet();
    }

    public long update(long receivedTime){
        return clock.updateAndGet(currentTime -> {
            return Math.max(currentTime, receivedTime) + 1;
        });
    }

    public long getTime(){
        return clock.get();
    }

}
