package com.gridnine.testing;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Flight> flights = FlightBuilder.createFlights();

        printHeader("Исходный список перелётов");
        printFlights(flights);

        List<FlightFilter> rules = new ArrayList<>();
        rules.add(new DepartureBeforeNowFilter());
        rules.add(new ArrivalBeforeDepartureFilter());
        rules.add(new ExcessiveGroundTimeFilter());

        String[] titles = new String[]{
                "Исключены: вылет до текущего момента времени",
                "Исключены: сегменты с прилётом раньше вылета",
                "Исключены: суммарное время на земле > 2 часов",

        };

        for (int i = 0; i < rules.size(); i++) {
            FlightFilter rule = rules.get(i);
            String title = titles[i];
            List<Flight> filtered = new ArrayList<>(flights);
            filtered.removeIf(rule::test);
            printHeader(title);
            printFlights(filtered);
        }
    }

    private static void printHeader(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    private static void printFlights(List<Flight> flights) {
        if (flights.isEmpty()) {
            System.out.println("<пусто>");
            return;
        }
        int index = 1;
        for (Flight flight : flights) {
            System.out.println(index + ") " + flight);
            index++;
        }
    }
}


