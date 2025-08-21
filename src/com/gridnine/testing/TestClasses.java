package com.gridnine.testing;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;


/**
 * Упрощённые модельные классы и фабрика тестовых данных.
 */
public final class TestClasses {
    private TestClasses() {}
}

/**
 * Перелёт как набор сегментов.
 */
class Flight {
    private final List<Segment> segments;

    public Flight(List<Segment> segments) {
        this.segments = new ArrayList<>(Objects.requireNonNull(segments));
    }

    public List<Segment> getSegments() {
        return new ArrayList<>(segments);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("Flight");
        for (Segment segment : segments) {
            builder.append(" ").append(segment);
        }
        return builder.toString();
    }
}

/**
 * Отдельный сегмент перелёта.
 */
class Segment {
    private final LocalDateTime departureDate;
    private final LocalDateTime arrivalDate;

    public Segment(LocalDateTime departureDate, LocalDateTime arrivalDate) {
        this.departureDate = Objects.requireNonNull(departureDate);
        this.arrivalDate = Objects.requireNonNull(arrivalDate);
    }

    public LocalDateTime getDepartureDate() {
        return departureDate;
    }

    public LocalDateTime getArrivalDate() {
        return arrivalDate;
    }

    @Override
    public String toString() {
        return String.format("[%s|%s]", departureDate, arrivalDate);
    }
}

/**
 * Фабрика тестовых перелётов.
 */
class FlightBuilder {
    public static List<Flight> createFlights() {
        LocalDateTime threeDaysFromNow = LocalDateTime.now().plusDays(3);

        return Arrays.asList(
                // Обычный перелёт на 2 часа
                new Flight(Arrays.asList(
                        new Segment(threeDaysFromNow, threeDaysFromNow.plusHours(2))
                )),

                // Обычный перелёт с двумя сегментами
                new Flight(Arrays.asList(
                        new Segment(threeDaysFromNow, threeDaysFromNow.plusHours(2)),
                        new Segment(threeDaysFromNow.plusHours(3), threeDaysFromNow.plusHours(5))
                )),

                // Вылет в прошлом
                new Flight(Arrays.asList(
                        new Segment(threeDaysFromNow.minusDays(6), threeDaysFromNow)
                )),

                // Прилёт раньше вылета
                new Flight(Arrays.asList(
                        new Segment(threeDaysFromNow, threeDaysFromNow.minusHours(6))
                )),

                // Долгая пересадка более 2 часов (3 часа на земле)
                new Flight(Arrays.asList(
                        new Segment(threeDaysFromNow, threeDaysFromNow.plusHours(2)),
                        new Segment(threeDaysFromNow.plusHours(5), threeDaysFromNow.plusHours(6))
                )),

                // Суммарное время на земле более 2 часов (2+2=4 часа)
                new Flight(Arrays.asList(
                        new Segment(threeDaysFromNow, threeDaysFromNow.plusHours(1)),
                        new Segment(threeDaysFromNow.plusHours(3), threeDaysFromNow.plusHours(4)),
                        new Segment(threeDaysFromNow.plusHours(6), threeDaysFromNow.plusHours(7))
                ))
        );
    }
}


