package ffWork.payment;

import ffWork.money.Money;

public class CardPayment extends Payment {
    private final String lastFourCardNumbers;

    public CardPayment(Money amount, String paymentId, PaymentStatus status, String lastFourCardNumbers) {
        super(amount, paymentId, status);
        this.lastFourCardNumbers = lastFourCardNumbers;
    }

    @Override
    public void capture() {
        if (getStatus() != PaymentStatus.INITIATED) {
            throw new IllegalStateException("Payment is not initiated");
        } else {
            setStatus(PaymentStatus.CAPTURED);
        }
    }

    public String getLastFourCardNumbers() {
        return lastFourCardNumbers;
    }
}
