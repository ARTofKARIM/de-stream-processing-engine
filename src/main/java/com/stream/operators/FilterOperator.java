package com.stream.operators;
import com.stream.core.Event;
import java.util.function.Predicate;

public class FilterOperator implements Operator {
    private final String name;
    private final Predicate<Event> predicate;
    public FilterOperator(String name, Predicate<Event> predicate) { this.name = name; this.predicate = predicate; }
    @Override public Event process(Event event) { return predicate.test(event) ? event : null; }
    @Override public String getName() { return "Filter:" + name; }
}
