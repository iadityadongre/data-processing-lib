package com.here.data_processing_lib.aggregator;

import com.here.data_processing_lib.model.Event;
import com.here.data_processing_lib.model.EventStats;

import java.util.HashSet;
import java.util.Set;

public class EventAggregator {
    private final String id;
    private long count;
    private long minTimestamp = Long.MAX_VALUE;
    private long maxTimestamp = Long.MIN_VALUE;
    private double sum;

    private final Set<Long> seenTimestamps = new HashSet<>();

    public EventAggregator(String id) {
        this.id = id;
    }

    public void add(Event event) {

        // duplicate
        if (!seenTimestamps.add(event.timestamp())) {
            return;
        }

        count++;

        minTimestamp = Math.min(minTimestamp, event.timestamp());
        maxTimestamp = Math.max(maxTimestamp, event.timestamp());

        sum += event.value();
    }

    public EventStats toStats() {

        double avg = count == 0 ? 0 : sum / count;

        return new EventStats(
                id,
                count,
                minTimestamp,
                maxTimestamp,
                avg
        );
    }
}
