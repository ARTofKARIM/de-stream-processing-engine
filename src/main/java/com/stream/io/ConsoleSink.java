package com.stream.io;
import com.stream.core.Event;
import com.stream.operators.Operator;

public class ConsoleSink implements Operator {
    @Override public Event process(Event event) { System.out.println("[OUT] " + event); return event; }
    @Override public String getName() { return "ConsoleSink"; }
}
