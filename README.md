# data-processing-lib

A high-performance, stream-based event aggregation library built with Java 17 and Spring Boot. Designed for scalable, concurrent processing and aggregation of event streams, with extensibility for custom validation and aggregation logic.

## Overview

data-processing-lib provides a robust foundation for processing large volumes of event data in a concurrent and thread-safe manner. It is suitable for use as a backend library in analytics, monitoring, or ETL pipelines where event deduplication, aggregation, and statistics are required.

## Architecture

- **Spring Boot**: Used for dependency management and potential integration with web or microservice environments.
- **Core Model**: Immutable records for `Event` and `EventStats`.
- **Aggregator**: `EventAggregator` handles deduplication, aggregation, and statistics computation per event ID.
- **Service Layer**: `EventProcessingService` orchestrates parallel processing, validation, and aggregation.
- **Validation**: `EventValidator` provides pluggable event validation logic.

## Key Classes

- `Event` (model): Immutable event data (id, timestamp, value).
- `EventStats` (model): Aggregated statistics for an event group (id, count, min/max timestamp, average value).
- `EventAggregator` (aggregator): Deduplicates events by timestamp, aggregates values, and computes stats. Supports combining for parallelism.
- `EventProcessingService` (service): Main entry point for processing streams of events. Handles parallelism, validation, and aggregation.
- `EventValidator` (util): Static validation logic for events (null checks, value checks).
- `DataProcessingLibApplication`: Spring Boot entry point (for integration or extension).

## Build & Test

- **Requirements**: Java 17+, Maven 3.8+
- **Build**:
  ```sh
  ./mvnw clean package
  ```
- **Test**:
  ```sh
  ./mvnw test
  ```

## Usage Example

As a library (in Java):

```java
Stream<Event> events = Stream.of(
    new Event("id1", 1640995200000L, 10.0),
    new Event("id1", 1640995201000L, 20.0),
    new Event("id2", 1640995202000L, 15.0)
); // example event stream
EventProcessingService service = new EventProcessingService();
Map<String, EventStats> stats = service.process(events);
// stats now contains aggregated statistics per event id
```

## Configuration

- Basic Spring Boot configuration in `src/main/resources/application.yaml`.
- No runtime configuration required for core library usage.

## Extension Points

- **Validation**: Extend or replace `EventValidator` for custom event validation logic.
- **Aggregation**: Extend `EventAggregator` for custom aggregation strategies.
- **Integration**: Use as a Spring Boot dependency for REST or batch processing.

## Contribution Guidelines

1. Fork the repository and create a feature branch.
2. Write clear, well-tested code. Follow Java and Spring best practices.
3. Ensure all tests pass (`./mvnw test`).
4. Submit a pull request with a detailed description.
