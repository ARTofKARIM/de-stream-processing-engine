# Stream Processing Engine (Java)

A lightweight stream processing engine with pluggable operators, windowing, and aggregation built in Java.

## Architecture
```
de-stream-processing-engine/
├── src/main/java/com/stream/
│   ├── core/
│   │   ├── Event.java      # Event data model
│   │   └── Pipeline.java   # Processing pipeline orchestrator
│   ├── operators/
│   │   ├── Operator.java, FilterOperator, MapOperator
│   │   ├── WindowOperator, AggregateOperator
│   └── io/ConsoleSink.java
├── src/test/java/
├── config/pipeline.yaml
└── pom.xml
```

## Installation
```bash
git clone https://github.com/mouachiqab/de-stream-processing-engine.git
cd de-stream-processing-engine && mvn clean install
mvn exec:java -Dexec.mainClass="com.stream.Main"
```

## Technologies
- Java 17, Maven, Concurrent Collections, GSON







