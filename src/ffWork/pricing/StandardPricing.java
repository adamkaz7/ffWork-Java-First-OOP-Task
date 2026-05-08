package ffWork.pricing;

import ffWork.domain.booking.Booking;
import ffWork.money.Money;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class StandardPricing implements PricingPolicy{
    public static final BigDecimal HOURS_IN_MINUTES = BigDecimal.valueOf(60);


    @Override
    public Money price(Booking booking) {
        int bookingDuration = booking.durationMinutes();

        BigDecimal totalAmount = booking.getResource()
                .hourlyRate()
                .getAmount()
                .multiply(BigDecimal.valueOf(bookingDuration))
                .divide(HOURS_IN_MINUTES, 2, RoundingMode.HALF_UP);

        return new Money(totalAmount);
    }
}
