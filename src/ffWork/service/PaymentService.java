package ffWork.service;

import ffWork.domain.booking.Booking;
import ffWork.money.Money;
import ffWork.payment.CardPayment;
import ffWork.payment.Payment;
import ffWork.repository.BookingRepository;

import java.util.Optional;

public class PaymentService {
    private final BookingRepository bookingRepository;

    public PaymentService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Payment pay(String bookingId, String lastFourCardNumbers) {
        Optional<Booking> bookings = bookingRepository.findById(bookingId);

        if (bookings.isEmpty()) {
            throw new IllegalArgumentException("Booking not found");
        }

        Booking booking = bookings.get();
        Money amount = booking.getCalculatedPrice();

        CardPayment payment = new CardPayment(amount, bookingId, lastFourCardNumbers);
        payment.capture();
        booking.setPayment(payment);

        return payment;
    }
}
