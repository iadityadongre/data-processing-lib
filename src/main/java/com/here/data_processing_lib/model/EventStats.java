package com.here.data_processing_lib.model;

public record EventStats(
        String id,
        long count,
        long minTimestamp,
        long maxTimestamp,
        double average
) {}
