package ffWork.money;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Money implements Comparable<Money> {
    private final BigDecimal amount;

    public Money(BigDecimal amount) {
        BigDecimal amountScaledToTwo = amount.setScale(2, RoundingMode.HALF_UP);
        if (amountScaledToTwo.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("The value needs to be positive");
        }
        this.amount = amountScaledToTwo;
    }

    public static Money of(String createAmountAsString) {
        return new Money(new BigDecimal(createAmountAsString));
    }

    public Money add(Money other) {
        return new Money(this.amount.add(other.amount));
    }

    public Money subtract(Money other) {
        BigDecimal resultSubtrack = this.amount.subtract(other.amount);
        if (resultSubtrack.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("You need more money");
        }

        return new Money(resultSubtrack);
    }

    public Money multiply(BigDecimal multiplier) {
        return new Money(this.amount.multiply(multiplier));
    }

    public BigDecimal getAmount() {
        return amount;
    }

    @Override
    public int compareTo(Money other) {
        return this.amount.compareTo(other.amount);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Money money = (Money) o;
        return Objects.equals(amount, money.amount);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(amount);
    }

    @Override
    public String toString() {
        return amount + " PLN";
    }
}
