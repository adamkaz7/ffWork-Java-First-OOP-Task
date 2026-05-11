package ffWork.domain.booking;

import ffWork.domain.resource.Resource;
import ffWork.domain.user.User;
import ffWork.money.Money;
import ffWork.payment.Payment;
import ffWork.time.FFDateTime;

public class Booking {
    private final String id;
    private final User user;
    private final Resource resource;
    private final FFDateTime start;
    private final FFDateTime end;
    private BookingStatus status;
    private Money calculatedPrice;
    private Payment payment;


    public Booking(String id, User user, Resource resource, FFDateTime start, FFDateTime end, BookingStatus status, Money calculatedPrice) {
        if (end.compareTo(start) <= 0) {
            throw new IllegalArgumentException("Invalid booking time range");
        }

        this.id = id;
        this.user = user;
        this.resource = resource;
        this.start = start;
        this.end = end;
        this.status = status;
        this.calculatedPrice = calculatedPrice;
    }

    public void confirm() {
        if (status != BookingStatus.PENDING) {
            throw new IllegalStateException("Only pending booking can be confirmed");
        } else {
            this.status = BookingStatus.CONFIRMED;
        }
    }

    public void cancel() {
        if (status == BookingStatus.PENDING || status == BookingStatus.CONFIRMED) {
            this.status = BookingStatus.CANCELLED;
        } else {
            throw new IllegalArgumentException("Cannot cancel this booking");
        }
    }

    public void complete() {
        if (status != BookingStatus.CONFIRMED) {
            throw new IllegalArgumentException("Only confirmed booking can be completed");
        } else {
            this.status = BookingStatus.COMPLETED;
        }
    }

    public int durationMinutes() {
        return start.minutesUntil(end);
    }

    public BookingStatus getStatus() {
        return status;
    }

    public FFDateTime getStart() {
        return start;
    }

    public FFDateTime getEnd() {
        return end;
    }

    public String getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Resource getResource() {
        return resource;
    }

    public Money getCalculatedPrice() {
        return calculatedPrice;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void setCalculatedPrice(Money calculatedPrice) {
        this.calculatedPrice = calculatedPrice;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id='" + id + '\'' +
                ", user=" + user +
                ", resource=" + resource +
                ", start=" + start +
                ", end=" + end +
                ", status=" + status +
                ", calculatedPrice=" + calculatedPrice +
                ", payment=" + payment +
                '}';
    }
}
