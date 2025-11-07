package com.stream;
import com.stream.core.*;
import com.stream.operators.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class PipelineTest {
    @Test public void testEventCreation() {
        Event e = new Event("key", 42);
        assertEquals("key", e.getKey());
        assertEquals(42, e.getValue());
        assertNotNull(e.getTimestamp());
    }
    @Test public void testFilterOperator() {
        FilterOperator filter = new FilterOperator("positive", ev -> (Integer) ev.getValue() > 0);
        assertNotNull(filter.process(new Event("k", 5)));
        assertNull(filter.process(new Event("k", -1)));
    }
    @Test public void testAggregateOperator() {
        AggregateOperator agg = new AggregateOperator();
        agg.process(new Event("k", 10.0));
        agg.process(new Event("k", 20.0));
        assertEquals(2, agg.getCount());
        assertEquals(30.0, agg.getSum(), 0.01);
    }
}
