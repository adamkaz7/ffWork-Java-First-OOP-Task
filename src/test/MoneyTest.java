package test;

import ffWork.money.Money;

import java.math.BigDecimal;

public class MoneyTest {
    public static void main(String[] args) {
        Money price = Money.of("430.35");
        Money secondPrice = Money.of("30.35");

        System.out.println("Price: " + price);
        System.out.println("Second price: " + secondPrice);

        System.out.println("Add: " + price.add(secondPrice));
        System.out.println("Subtract: " + price.subtrack(secondPrice));
        System.out.println("Multiply: " + price.multiply(new BigDecimal("2")));

        System.out.println("Compare price vs secondPrice: " + price.compareTo(secondPrice));
    }
}
