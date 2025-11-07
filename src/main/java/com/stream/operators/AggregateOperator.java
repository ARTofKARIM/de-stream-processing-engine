package com.stream.operators;
import com.stream.core.Event;
import java.util.concurrent.atomic.*;

public class AggregateOperator implements Operator {
    private final AtomicLong count = new AtomicLong(0);
    private final AtomicReference<Double> sum = new AtomicReference<>(0.0);
    @Override
    public Event process(Event event) {
        count.incrementAndGet();
        if (event.getValue() instanceof Number) {
            sum.updateAndGet(v -> v + ((Number) event.getValue()).doubleValue());
        }
        event.addMetadata("running_count", count.get());
        event.addMetadata("running_sum", sum.get());
        return event;
    }
    @Override public String getName() { return "Aggregate"; }
    public long getCount() { return count.get(); }
    public double getSum() { return sum.get(); }
}
