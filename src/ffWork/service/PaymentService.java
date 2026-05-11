package ffWork.service;

import ffWork.domain.booking.Booking;
import ffWork.domain.booking.BookingStatus;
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
        Optional<Booking> foundBooking = bookingRepository.findById(bookingId);

        if (foundBooking.isEmpty()) {
            throw new IllegalArgumentException("Booking not found");
        }

        Booking booking = foundBooking.get();

        if (booking.getPayment() != null) {
            throw new IllegalStateException("Booking is already paid");
        }

        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new IllegalStateException("Only confirmed bookings can be paid");
        }

        Money amount = booking.getCalculatedPrice();

        CardPayment payment = new CardPayment(amount, bookingId, lastFourCardNumbers);
        payment.capture();
        booking.setPayment(payment);

        return payment;
    }
}
