package ffWork.service;

import ffWork.domain.booking.Booking;
import ffWork.domain.booking.BookingStatus;
import ffWork.domain.resource.Device;
import ffWork.domain.resource.Resource;
import ffWork.domain.user.User;
import ffWork.money.Money;
import ffWork.pricing.PricingPolicy;
import ffWork.pricing.StandardPricing;
import ffWork.repository.BookingRepository;
import ffWork.repository.ResourceRepository;
import ffWork.repository.UserRepository;
import ffWork.time.FFDateTime;

import java.util.List;
import java.util.Optional;

public class BookingService {
    private final UserRepository userRepository;
    private final ResourceRepository resourceRepository;
    private final BookingRepository bookingRepository;
    private PricingPolicy pricingPolicy;

    private int bookingCounter = 1;

    public BookingService(UserRepository userRepository, ResourceRepository resourceRepository,
                          BookingRepository bookingRepository, PricingPolicy pricingPolicy) {
        this.userRepository = userRepository;
        this.resourceRepository = resourceRepository;
        this.bookingRepository = bookingRepository;
        this.pricingPolicy = pricingPolicy;
    }

    public Booking book(User user, Resource resource, FFDateTime start, FFDateTime end) {
        if (end.compareTo(start) <= 0) {
            throw new IllegalArgumentException("End needs to be after start!");
        }

        int overLapBookings = 0;

        for (Booking existingBooking : bookingRepository.findAll()) {
            boolean sameResource = existingBooking.getResource().equals(resource);

            boolean activeStatus = existingBooking.getStatus() == BookingStatus.PENDING
                    || existingBooking.getStatus() == BookingStatus.CONFIRMED;

            boolean overlappingTime = start.compareTo(existingBooking.getEnd()) < 0
                    && existingBooking.getStart().compareTo(end) < 0;

            if (sameResource && activeStatus && overlappingTime) {
                overLapBookings++;
            }
        }

        if (resource instanceof Device device) {
            if (overLapBookings >= device.getQuantity()) {
                throw new IllegalStateException("Not enough devices");
            }
        } else {
            if (overLapBookings > 0) {
                throw new IllegalStateException("Resource is already booked");
            }
        }

        String bookingId = generateBookingId(start);

        Booking newBooking = new Booking(
                bookingId,
                user,
                resource,
                start,
                end,
                BookingStatus.PENDING,
                null
        );

        Money price = pricingPolicy.price(newBooking);

        newBooking.setCalculatedPrice(price);

        bookingRepository.add(newBooking);

        return newBooking;
    }

    private String generateBookingId(FFDateTime start) {
        String date = start.toString().substring(0,10).replace("-", "");
        return "BK-" + date + "-" + bookingCounter++;
    }

    public Booking book(User user, Resource resource, FFDateTime start, int durationMinutes) {
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }

        FFDateTime end = start.plusMinutes(durationMinutes);

        return book(user, resource, start, end);
    }


    public void confirm(String bookingId) {
        Booking booking = findBookingOrThrowException(bookingId);
        booking.confirm();
    }

    public void cancel(String bookingId) {
        Booking booking = findBookingOrThrowException(bookingId);
        booking.cancel();
    }

    public void complete (String bookingId) {
        Booking booking = findBookingOrThrowException(bookingId);
        booking.complete();
    }

    private Booking findBookingOrThrowException(String bookingId) {
        Optional<Booking> foundBookings = bookingRepository.findById(bookingId);

        if (foundBookings.isPresent()) {
            return foundBookings.get();
        }

        throw new IllegalArgumentException("Booking not found");
    }

    public PricingPolicy getPricingPolicy() {
        return pricingPolicy;
    }

    public void setPricingPolicy(PricingPolicy pricingPolicy) {
        this.pricingPolicy = pricingPolicy;
    }

    public List<Booking> list() {
        return bookingRepository.findAll();
    }
}
