package ffWork.domain.resource;

import ffWork.money.Money;

import java.util.Set;

public class Room extends Resource {
    private static final Money BASE_RATE_PER_HOUR = Money.of("60");

    private final int seats;
    private final Set<String> equipment;

    public Room(String name, Money customHourlyRate, int seats, Set<String> equipment) {
        super(name, customHourlyRate);

        if (seats <= 0) {
            throw new IllegalArgumentException("Seats must be positive");
        }

        if (equipment == null) {
            throw new IllegalArgumentException("Equipment cannot be null");
        }

        this.seats = seats;
        this.equipment = equipment;
    }

    @Override
    protected Money baseRatePerHour() {
        return BASE_RATE_PER_HOUR;
    }

    @Override
    public String describe() {
        return "Room: " + getName() + ", seats: " + seats + ", equipment: " + equipment;
    }

    public int getSeats() {
        return seats;
    }

    public Set<String> getEquipment() {
        return equipment;
    }

    @Override
    public String toString() {
        return describe();
    }
}
