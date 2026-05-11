package ffWork.domain.resource;

import ffWork.money.Money;

public class Desk extends Resource {
    private static final Money HOT_DESK_RATE = Money.of("50");
    private static final Money FIXED_DESK_RATE = Money.of("70");

    private final DeskType deskType;

    public Desk(String name, Money customHourlyRate, DeskType deskType) {
        super(name, customHourlyRate);

        if (deskType == null) {
            throw new IllegalArgumentException("Desk type cannot be null");
        }

        this.deskType = deskType;
    }

    @Override
    protected Money baseRatePerHour() {
        if (deskType == DeskType.HOT) {
            return HOT_DESK_RATE;
        }

        return FIXED_DESK_RATE;
    }

    @Override
    public String describe() {
        return "Desk: " + getName() + ", type: " + deskType;
    }

    public enum DeskType {HOT, FIXED}

    @Override
    public String toString() {
        return describe();
    }
}
