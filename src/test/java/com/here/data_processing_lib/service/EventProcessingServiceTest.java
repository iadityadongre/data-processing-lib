package com.here.data_processing_lib.service;


import com.here.data_processing_lib.model.Event;
import com.here.data_processing_lib.model.EventStats;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
class EventProcessingServiceTest {

    private static final Logger logger = LoggerFactory.getLogger(EventProcessingServiceTest.class);
    private final EventProcessingService service = new EventProcessingService();

    @Test
    void testEmptyStream() {

        Map<String, EventStats> result =
                service.process(Stream.empty());

        assertTrue(result.isEmpty());
        logger.info("testEmptyStream result: {}", result);
    }

    @Test
    void testSingleEvent() {

        Event event = new Event("A", 1000, 10.0);

        Map<String, EventStats> result =
                service.process(Stream.of(event));

        EventStats stats = result.get("A");

        assertEquals(1, stats.count());
        assertEquals(1000, stats.minTimestamp());
        assertEquals(1000, stats.maxTimestamp());
        assertEquals(10.0, stats.average());
        logger.info("testSingleEvent stats: {}", stats);
    }

    @Test
    void testDuplicatesIgnored() {

        Stream<Event> events = Stream.of(
                new Event("A", 1000, 10),
                new Event("A", 1000, 20) // duplicate
        );

        Map<String, EventStats> result = service.process(events);

        EventStats stats = result.get("A");

        assertEquals(1, stats.count());
        logger.info("testDuplicatesIgnored stats: {}", stats);
    }

    @Test
    void testInvalidEventsIgnored() {

        Stream<Event> events = Stream.of(
                new Event("A", 1000, -5),
                new Event("A", 2000, Double.NaN),
                new Event("A", 3000, 10)
        );

        Map<String, EventStats> result = service.process(events);

        EventStats stats = result.get("A");

        assertEquals(1, stats.count());
        logger.info("testInvalidEventsIgnored stats: {}", stats);
    }

    @Test
    void testMinMax() {

        Stream<Event> events = Stream.of(
                new Event("A", 1000, 10),
                new Event("A", 2000, 20),
                new Event("A", 3000, 30)
        );

        Map<String, EventStats> result = service.process(events);

        EventStats stats = result.get("A");

        assertEquals(3, stats.count());
        logger.info("testMinMax stats: {}", stats);
    }
}