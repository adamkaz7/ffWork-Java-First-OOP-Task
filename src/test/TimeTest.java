package test;

import ffWork.time.FFDateTime;

public class TimeTest {
    public static void main(String[] args) {
        FFDateTime dateTime1 = FFDateTime.parse("2025-09-15T10:00");
        FFDateTime dateTime2 = FFDateTime.parse("2025-09-15T12:00");

        System.out.println(dateTime1);
        System.out.println(dateTime2);

        System.out.println("Start epoch minutes: " + dateTime1.toEpochMinutes());
        System.out.println("End epoch minutes: " + dateTime2.toEpochMinutes());

        System.out.println("Minutes Between: " + dateTime1.minutesUntil(dateTime2));

        FFDateTime plus90Minutes = dateTime1.plusMinutes(90);
        System.out.println("dateTime1 plus 90 minutes: " + plus90Minutes);
    }
}
