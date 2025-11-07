package com.stream.core;
import com.stream.operators.Operator;
import java.util.*;
import java.util.concurrent.*;

public class Pipeline {
    private final String name;
    private final List<Operator> operators = new ArrayList<>();
    private final BlockingQueue<Event> inputQueue;
    private final ExecutorService executor;
    private volatile boolean running = false;

    public Pipeline(String name, int bufferSize, int parallelism) {
        this.name = name;
        this.inputQueue = new LinkedBlockingQueue<>(bufferSize);
        this.executor = Executors.newFixedThreadPool(parallelism);
    }
    public Pipeline addOperator(Operator op) { operators.add(op); return this; }
    public void submit(Event event) throws InterruptedException { inputQueue.put(event); }

    public void start() {
        running = true;
        System.out.println("Pipeline '" + name + "' started with " + operators.size() + " operators");
        executor.submit(() -> {
            while (running) {
                try {
                    Event event = inputQueue.poll(100, TimeUnit.MILLISECONDS);
                    if (event != null) processEvent(event);
                } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        });
    }
    private void processEvent(Event event) {
        Event current = event;
        for (Operator op : operators) {
            current = op.process(current);
            if (current == null) break;
        }
    }
    public void stop() { running = false; executor.shutdown(); System.out.println("Pipeline '" + name + "' stopped"); }
    public int queueSize() { return inputQueue.size(); }
}
