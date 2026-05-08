package test;

import ffWork.domain.booking.Booking;
import ffWork.domain.booking.BookingStatus;
import ffWork.domain.resource.Desk;
import ffWork.domain.user.IndividualUser;
import ffWork.money.Money;
import ffWork.pricing.HappyHoursPricing;
import ffWork.pricing.PricingPolicy;
import ffWork.pricing.StandardPricing;
import ffWork.time.FFDateTime;

class PricingTest {
    public static void main(String[] args) {
        IndividualUser individualUser = new IndividualUser(
                "jankowalski@email.com",
                "Jan Kowalski",
                "D02"
        );

        Desk desk = new Desk(
                "Desk 1",
                Money.of("60"),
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

        PricingPolicy standard = new StandardPricing();
        System.out.println(standard.price(booking));


        Booking happyHoursBooking = new Booking(
                "Book2",
                individualUser,
                desk,
                FFDateTime.parse("2025-09-15T14:00"),
                FFDateTime.parse("2025-09-15T16:00"),
                BookingStatus.PENDING,
                Money.of("100")
        );

        HappyHoursPricing happyHoursPricing = new HappyHoursPricing();
        System.out.println(happyHoursPricing.price(happyHoursBooking));
    }
}
