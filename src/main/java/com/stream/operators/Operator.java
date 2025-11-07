package com.stream.operators;
import com.stream.core.Event;
public interface Operator {
    Event process(Event event);
    String getName();
}
