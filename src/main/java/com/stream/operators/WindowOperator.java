package com.stream.operators;
import com.stream.core.Event;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;

public class WindowOperator implements Operator {
    private final int windowSeconds;
    private final Queue<Event> window = new ConcurrentLinkedQueue<>();
    public WindowOperator(int windowSeconds) { this.windowSeconds = windowSeconds; }

    @Override
    public Event process(Event event) {
        window.add(event);
        Instant cutoff = Instant.now().minusSeconds(windowSeconds);
        window.removeIf(e -> e.getTimestamp().isBefore(cutoff));
        event.addMetadata("window_size", window.size());
        return event;
    }
    @Override public String getName() { return "Window:" + windowSeconds + "s"; }
    public int getWindowSize() { return window.size(); }
}
