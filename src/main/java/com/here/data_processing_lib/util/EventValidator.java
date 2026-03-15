package com.here.data_processing_lib.util;

import com.here.data_processing_lib.model.Event;

public class EventValidator {

    public static boolean isValid(Event event) {
        return event != null
                && event.id() != null
                && !Double.isNaN(event.value())
                && event.value() >= 0;
    }
}
