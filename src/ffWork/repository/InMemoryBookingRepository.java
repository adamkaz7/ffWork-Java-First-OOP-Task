package ffWork.repository;

import ffWork.domain.booking.Booking;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryBookingRepository implements BookingRepository {
    private final List<Booking> bookings = new ArrayList<>();

    @Override
    public void add(Booking booking) {
        bookings.add(booking);
    }

    @Override
    public Optional<Booking> findById(String id) {
        for (Booking booking : bookings) {
            if (booking.getId().equals(id)) {
                return Optional.of(booking);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Booking> findAll() {
        return List.copyOf(bookings);
    }
}
