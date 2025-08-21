package com.gridnine.testing;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;


@DisplayName("Фильтры перелётов")
class FlightFiltersTest {

    @Test
    @DisplayName("Вылет до текущего момента — исключается 1 перелёт")
    void testDepartureBeforeNowFilter_excludesOneFlight() {
        List<Flight> flights = FlightBuilder.createFlights();
        FlightFilter filter = new DepartureBeforeNowFilter();
        long excluded = flights.stream().filter(filter::test).count();
        assertEquals(1L, excluded);
    }

    @Test
    @DisplayName("Прилёт раньше вылета — исключается 1 перелёт")
    void testArrivalBeforeDepartureFilter_excludesOneFlight() {
        List<Flight> flights = FlightBuilder.createFlights();
        FlightFilter filter = new ArrivalBeforeDepartureFilter();
        long excluded = flights.stream().filter(filter::test).count();
        assertEquals(1L, excluded);
    }

    @Test
    @DisplayName("Суммарное время на земле > 2ч — исключаются 2 перелёта")
    void testExcessiveGroundTimeFilter_excludesTwoFlights() {
        List<Flight> flights = FlightBuilder.createFlights();
        FlightFilter filter = new ExcessiveGroundTimeFilter();
        long excluded = flights.stream().filter(filter::test).count();
        assertEquals(2L, excluded);
    }

    @Test
    @DisplayName("Каждое правило по отдельности даёт ожидаемый размер списка")
    void testEachRuleIndependently_filtersAsExpected() {
        List<Flight> flights = FlightBuilder.createFlights();

        List<Flight> filteredByPastDeparture = new ArrayList<>(flights);
        filteredByPastDeparture.removeIf(new DepartureBeforeNowFilter()::test);
        assertEquals(5, filteredByPastDeparture.size());

        List<Flight> filteredByArrivalBeforeDeparture = new ArrayList<>(flights);
        filteredByArrivalBeforeDeparture.removeIf(new ArrivalBeforeDepartureFilter()::test);
        assertEquals(5, filteredByArrivalBeforeDeparture.size());

        List<Flight> filteredByGroundTime = new ArrayList<>(flights);
        filteredByGroundTime.removeIf(new ExcessiveGroundTimeFilter()::test);
        assertEquals(4, filteredByGroundTime.size());
    }
}


