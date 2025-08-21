package com.gridnine.testing;

/**
 * Правило фильтрации перелётов. Возвращает true, если перелёт нужно исключить.
 */

public interface FlightFilter {
    boolean test(Flight flight);
}


