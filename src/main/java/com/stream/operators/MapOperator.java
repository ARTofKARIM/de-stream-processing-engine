package com.stream.operators;
import com.stream.core.Event;
import java.util.function.Function;

public class MapOperator implements Operator {
    private final String name;
    private final Function<Event, Event> mapper;
    public MapOperator(String name, Function<Event, Event> mapper) { this.name = name; this.mapper = mapper; }
    @Override public Event process(Event event) { return mapper.apply(event); }
    @Override public String getName() { return "Map:" + name; }
}
