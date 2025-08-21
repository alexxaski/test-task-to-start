package com.gridnine.testing;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;


public class ExcessiveGroundTimeFilter implements FlightFilter {
    private final long limitMinutes;

    public ExcessiveGroundTimeFilter() {
        this(120);
    }

    public ExcessiveGroundTimeFilter(long limitMinutes) {
        this.limitMinutes = limitMinutes;
    }

    @Override
    public boolean test(Flight flight) {
        List<Segment> segments = flight.getSegments();
        if (segments.size() < 2) {
            return false;
        }
        long totalGroundMinutes = 0;
        for (int i = 0; i < segments.size() - 1; i++) {
            LocalDateTime prevArrival = segments.get(i).getArrivalDate();
            LocalDateTime nextDeparture = segments.get(i + 1).getDepartureDate();
            totalGroundMinutes += Duration.between(prevArrival, nextDeparture).toMinutes();
            if (totalGroundMinutes > limitMinutes) {
                return true;
            }
        }
        return totalGroundMinutes > limitMinutes;
    }
}


