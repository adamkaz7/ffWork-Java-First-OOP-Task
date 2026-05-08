package test;

import ffWork.domain.booking.Booking;
import ffWork.domain.booking.BookingStatus;
import ffWork.domain.resource.Desk;
import ffWork.domain.user.IndividualUser;
import ffWork.money.Money;
import ffWork.time.FFDateTime;

class BookingTest {
    public static void main(String[] args) {
        IndividualUser individualUser = new IndividualUser(
                "jankowalski@email.com",
                "Jan Kowalski",
                "123");

        Desk desk = new Desk(
                "Desk 1",
                null,
                Desk.DeskType.HOT
        );

        Booking booking = new Booking(
                "Book1",
                individualUser,
                desk,
                FFDateTime.parse("2025-09-15T10:00"),
                FFDateTime.parse("2025-09-15T15:00"),
                BookingStatus.PENDING,
                Money.of("100")
        );

        System.out.println("Duration: " + booking.durationMinutes());

        System.out.println("Status before confirm: " + booking.getStatus());
        booking.confirm();
        System.out.println("Status before confirm: " + booking.getStatus());

        booking.complete();
        System.out.println("Status after complete: " + booking.getStatus());
    }
}
