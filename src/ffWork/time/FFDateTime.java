package ffWork.time;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

/*
Uses LocaDateTime instead of custom fields.
It handles validation and time calculations automatically
Difference: uses real calendar instead of simplified 30-day months
 */

public final class FFDateTime implements Comparable<FFDateTime> {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
    private final LocalDateTime dateTime;

    private FFDateTime(int year, int month, int day, int hour, int minute) {
        this.dateTime = LocalDateTime.of(year, month, day, hour, minute);
    }

    public FFDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public static FFDateTime of(int year, int month, int day, int hour, int minute) {
        return new FFDateTime(year, month, day, hour, minute);
    }

    public static FFDateTime parse(String iso) {
        try {
            return new FFDateTime(LocalDateTime.parse(iso, FORMATTER));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Incorrect date format: " + iso);
        }
    }

    public int toEpochMinutes() {
        return Math.toIntExact(dateTime.toEpochSecond(ZoneOffset.UTC) / 60);
    }

    public FFDateTime plusMinutes(int minutes) {
        return new FFDateTime(dateTime.plusMinutes(minutes));
    }

    public int minutesUntil(FFDateTime other) {
        return other.toEpochMinutes() - this.toEpochMinutes();
    }

    @Override
    public int compareTo(FFDateTime other) {
        return Integer.compare(this.toEpochMinutes(), other.toEpochMinutes());
    }

    public static FFDateTime getCurrentDate() {
        LocalDateTime currentDate = LocalDateTime.now();

        return FFDateTime.of(
                currentDate.getYear(),
                currentDate.getMonthValue(),
                currentDate.getDayOfMonth(),
                currentDate.getHour(),
                currentDate.getMinute()
        );
    }

    public String getDate() {
        return dateTime.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
    }

    @Override
    public String toString() {
        return dateTime.format(FORMATTER);
    }

    public int getHour() {
        return dateTime.getHour();
    }
}
