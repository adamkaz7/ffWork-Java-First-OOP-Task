package ffWork.pricing;

import ffWork.domain.booking.Booking;
import ffWork.money.Money;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class StandardPricing implements PricingPolicy {
    public static final int MINUTES_PER_HOUR = 60;

    @Override
    public Money price(Booking booking) {
        int bookingDuration = booking.durationMinutes();
        BigDecimal hourlyRate = booking.getResource().hourlyRate().getAmount();
        BigDecimal totalAmount = hourlyRate.multiply(BigDecimal
                .valueOf(bookingDuration)
                .divide(BigDecimal.valueOf(MINUTES_PER_HOUR), 2, RoundingMode.HALF_UP));
        return new Money(totalAmount);
    }
}
