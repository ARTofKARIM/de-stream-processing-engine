package com.stream;
import com.stream.core.*;
import com.stream.operators.*;
import com.stream.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Pipeline pipeline = new Pipeline("demo", 1024, 4);
        pipeline.addOperator(new FilterOperator("nonNull", e -> e.getValue() != null))
                .addOperator(new WindowOperator(60))
                .addOperator(new AggregateOperator())
                .addOperator(new ConsoleSink());
        pipeline.start();
        for (int i = 0; i < 20; i++) {
            pipeline.submit(new Event("sensor_" + (i % 3), Math.random() * 100));
            Thread.sleep(100);
        }
        Thread.sleep(500);
        pipeline.stop();
    }
}
