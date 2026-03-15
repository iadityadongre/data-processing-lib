package com.here.data_processing_lib.service;

import com.here.data_processing_lib.aggregator.EventAggregator;
import com.here.data_processing_lib.model.Event;
import com.here.data_processing_lib.model.EventStats;
import com.here.data_processing_lib.util.EventValidator;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toMap;

public class EventProcessingService {

    public Map<String, EventStats> process(Stream<Event> events) {

        ConcurrentHashMap<String, EventAggregator> map = new ConcurrentHashMap<>();

        events
                .parallel()
                .filter(EventValidator::isValid)
                .forEach(event -> {

                    map.compute(event.id(), (id, agg) -> {
                        // initialize with some value, if not present for the first time
                        if (agg == null) {
                            agg = new EventAggregator(id);
                        }

                        agg.add(event);
                        return agg;
                    });

                });

        return map.entrySet()
                .stream()
                .collect(Collectors.
                        toMap(
                                Map.Entry::getKey,
                                e -> e.getValue().toStats()
                        )
                );
    }
}
