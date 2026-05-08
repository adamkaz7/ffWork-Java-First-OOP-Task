package ffWork.pricing;

import ffWork.domain.booking.Booking;
import ffWork.money.Money;

import java.math.BigDecimal;

public class HappyHoursPricing implements PricingPolicy {
    private static final int HAPPY_HOURS_START = 14;
    private static final int HAPPY_HOURS_END = 16;
    private static final BigDecimal HAPPY_HOURS_DISCOUNT = new BigDecimal("0.70");

    private final StandardPricing standardPricing = new StandardPricing();

    @Override
    public Money price(Booking booking) {
        Money basePrice = standardPricing.price(booking);

        int startHour = booking.getStart().getHour();

        if (startHour >= HAPPY_HOURS_START && startHour < HAPPY_HOURS_END) {
            return basePrice.multiply(HAPPY_HOURS_DISCOUNT);
        }

        return basePrice;
    }
}
