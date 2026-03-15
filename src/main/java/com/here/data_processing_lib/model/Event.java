package com.here.data_processing_lib.model;

public record Event(
        String id,
        long timestamp,
        double value
) {}
