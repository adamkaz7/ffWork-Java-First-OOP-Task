package test;

import ffWork.cli.ReplCli;
import ffWork.pricing.StandardPricing;
import ffWork.repository.*;
import ffWork.service.BillingService;
import ffWork.service.BookingService;
import ffWork.service.PaymentService;

public class CliTest {
    public static void main(String[] args) {
        UserRepository userRepository = new InMemoryUserRepository();
        ResourceRepository resourceRepository = new InMemoryResourceRepository();
        BookingRepository bookingRepository = new InMemoryBookingRepository();

        StandardPricing standardPricing = new StandardPricing();

        BookingService bookingService = new BookingService(
                userRepository, resourceRepository, bookingRepository, standardPricing
        );

        PaymentService paymentService = new PaymentService(bookingRepository);

        BillingService billingService = new BillingService();

        ReplCli replCli = new ReplCli(
                bookingService, paymentService, billingService, userRepository, resourceRepository
        );

        replCli.start();
    }
}
