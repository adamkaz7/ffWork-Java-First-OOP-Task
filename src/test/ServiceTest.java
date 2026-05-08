package test;

import ffWork.domain.booking.Booking;
import ffWork.domain.resource.Room;
import ffWork.domain.user.IndividualUser;
import ffWork.money.Money;
import ffWork.payment.Invoice;
import ffWork.payment.Payment;
import ffWork.pricing.PricingPolicy;
import ffWork.pricing.StandardPricing;
import ffWork.repository.*;
import ffWork.service.BillingService;
import ffWork.service.BookingService;
import ffWork.service.PaymentService;
import ffWork.time.FFDateTime;

import java.util.Set;

public class ServiceTest {
    public static void main(String[] args) {
        UserRepository userRepository = new InMemoryUserRepository();
        BookingRepository bookingRepository = new InMemoryBookingRepository();
        ResourceRepository resourceRepository = new InMemoryResourceRepository();

        PricingPolicy pricingPolicy = new StandardPricing();

        BookingService bookingService = new BookingService(
                userRepository, resourceRepository, bookingRepository, pricingPolicy
        );

        IndividualUser individualUser = new IndividualUser(
                "jankowalski@email.com",
                "Jan Kowalski",
                "123");
        userRepository.add(individualUser);

        Set<String> equipment = Set.of("Laptop", "Speakers", "Board");
        Room room = new Room (
                "Room 1",
                Money.of("100"),
                10,
                equipment
        );

        FFDateTime start = FFDateTime.of(2026, 5, 1, 10, 0);
        FFDateTime end = FFDateTime.of(2026, 5, 1, 12, 0);

        Booking booking = bookingService.book(
                individualUser,
                room,
                start,
                end
        );

        System.out.println(booking);
        System.out.println(booking.getCalculatedPrice());

        bookingService.confirm(booking.getId());

        PaymentService paymentService = new PaymentService(bookingRepository);
        Payment payment = paymentService.pay(booking.getId(), "1234");

        System.out.println(payment);
        System.out.println(booking.getPayment());

        BillingService billingService = new BillingService();
        Invoice invoice = billingService.toInvoice(booking);

        System.out.println(invoice);
    }
}
