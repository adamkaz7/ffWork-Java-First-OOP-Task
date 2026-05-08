package ffWork.domain.resource;

import ffWork.money.Money;

public class Device extends Resource {
    private static final Money BASE_RATE_PER_HOUR = Money.of("30");

    private final int quantity;

    public Device(String name, Money customHourlyRate, int quantity) {
        super(name, customHourlyRate);

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        this.quantity = quantity;
    }

    @Override
    protected Money baseRatePerHour() {
        return BASE_RATE_PER_HOUR;
    }

    @Override
    public String describe() {
        return "Device: " + getName() + ", quantity, " + quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return describe();
    }
}
