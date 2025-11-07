package com.stream.core;
import java.time.Instant;
import java.util.Map;
import java.util.HashMap;

public class Event {
    private final String key;
    private final Object value;
    private final Instant timestamp;
    private final Map<String, Object> metadata;

    public Event(String key, Object value) {
        this.key = key;
        this.value = value;
        this.timestamp = Instant.now();
        this.metadata = new HashMap<>();
    }
    public Event(String key, Object value, Instant timestamp) {
        this.key = key;
        this.value = value;
        this.timestamp = timestamp;
        this.metadata = new HashMap<>();
    }
    public String getKey() { return key; }
    public Object getValue() { return value; }
    public Instant getTimestamp() { return timestamp; }
    public Map<String, Object> getMetadata() { return metadata; }
    public void addMetadata(String k, Object v) { metadata.put(k, v); }
    @Override public String toString() { return String.format("Event[%s=%s@%s]", key, value, timestamp); }
}
