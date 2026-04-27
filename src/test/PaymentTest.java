package test;

import ffWork.domain.user.IndividualUser;
import ffWork.money.Money;
import ffWork.payment.CardPayment;
import ffWork.payment.Invoice;
import ffWork.payment.PaymentStatus;
import ffWork.time.FFDateTime;

class PaymentTest {
    public static void main(String[] args) {
        CardPayment cardPayment = new CardPayment(
                Money.of("160.00"),
                "Pay1",
                PaymentStatus.INITIATED,
                "0040"
        );

        System.out.println("Before capture: " + cardPayment.getStatus());

        cardPayment.capture();

        System.out.println("After capture: " + cardPayment.getStatus());

        System.out.println("Last 4 numbers of card: " + cardPayment.getLastFourCardNumbers());

        IndividualUser user = new IndividualUser(
                "jankowalski@email.com",
                "Jan Kowalski",
                "123"
        );

        Invoice invoice = new Invoice(
            "AAA-123456789-1",
                FFDateTime.of(2025, 9, 21, 12, 0),
                user,
                Money.of("100"),
                "Rezerwacja sali"
        );

        System.out.println(invoice);
    }
}
