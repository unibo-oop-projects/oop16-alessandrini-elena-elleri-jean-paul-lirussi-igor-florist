package controller;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * A final class with some utility methods working with @LocalDate.
 *
 */
public final class DateUtility {
    private DateUtility() {
    }

    /**
     * A method that returns true if a LocalDate is between other two LocalDate.
     * 
     * @param day
     *            the day of interest
     * @param from
     *            first day of the range
     * @param to
     *            last day of the range
     * @throws IllegalArgumentException
     *             if an argument is @null
     * @return true if @day is between @from and @to, false otherwise.
     */
    public static boolean isBetween(final LocalDate day, final LocalDate from, final LocalDate to) {
        if (Objects.isNull(day) || Objects.isNull(from) || Objects.isNull(to)) {
            throw new IllegalArgumentException("Cannot have null values");
        }
        return !day.isAfter(to) && !day.isBefore(from);
    }

    /**
     * Returns a Set of all dates between @from and @to.
     * 
     * @param from
     *            first day of considered range
     * @param to
     *            last day of considered range
     * @throws IllegalArgumentException
     *             if an argument is @null
     * @return a Set of LocalDate between @from and @to
     */
    public static Set<LocalDate> datesBetween(final LocalDate from, final LocalDate to) {
        if (Objects.isNull(from) || Objects.isNull(to)) {
            throw new IllegalArgumentException("Cannot have null values");
        }
        return IntStream.range(0, (int) from.until(to, ChronoUnit.DAYS) + 1)
                        .boxed()
                        .map(i->from.plusDays(i))
                        .collect(Collectors.toSet());
    }

    /**
     * Convert from @Date to @LocalDate.
     * 
     * @param d
     *            the date to convert
     * @throws IllegalArgumentException
     *             if argument is @null
     * @return the corresponding @LocalDate
     */
    public static LocalDate convert(final Date d) {
        if (Objects.isNull(d)) {
            throw new IllegalArgumentException("Cannot have null values");
        }
        return d.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
    }
}
