package edu.campus.booking.booking;

import java.time.*;
import java.util.List;
import java.util.stream.IntStream;

public final class Slots {
    public static final int HORIZON = 30;
    public static final LocalTime OPEN = LocalTime.of(8, 0);
    public static final LocalTime CLOSE = LocalTime.of(20, 0);

    private Slots() {}

    public static List<LocalTime> times() {
        return IntStream.range(0, 24).mapToObj(i -> OPEN.plusMinutes(i * 30L)).toList();
    }

    public static boolean open(LocalDate day, LocalDateTime now) {
        return day.getDayOfWeek() != DayOfWeek.SUNDAY && !day.isBefore(now.toLocalDate())
            && !day.isAfter(now.toLocalDate().plusDays(HORIZON));
    }

    static boolean aligned(LocalTime t) {
        return t.toNanoOfDay() % Duration.ofMinutes(30).toNanos() == 0;
    }

    public static boolean valid(LocalDate day, LocalTime start, LocalTime end, LocalDateTime now) {
        return open(day, now) && day.atTime(start).isAfter(now)
            && !start.isBefore(OPEN) && !end.isAfter(CLOSE)
            && aligned(start) && aligned(end) && end.isAfter(start)
            && Duration.between(start, end).toMinutes() <= 240;
    }
}
