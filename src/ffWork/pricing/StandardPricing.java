package ffWork.pricing;

import ffWork.domain.booking.Booking;
import ffWork.money.Money;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class StandardPricing implements PricingPolicy{
    public static final int HOURS_IN_MINUTES = 60;


    @Override
    public Money price(Booking booking) {
        int bookingDuration = booking.durationMinutes();

        BigDecimal hourlyRate = booking.getResource().hourlyRate().getAmount();

        BigDecimal price = hourlyRate
                .divide(BigDecimal.valueOf(HOURS_IN_MINUTES), 2, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(bookingDuration));

        return new Money(price);
    }
}
