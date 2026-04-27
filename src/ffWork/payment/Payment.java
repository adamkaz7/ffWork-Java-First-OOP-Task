package ffWork.payment;

import ffWork.money.Money;

public abstract class Payment {
    private Money amount;
    private String paymentId;
    private PaymentStatus status;

    public Payment(Money amount, String paymentId, PaymentStatus status) {
        this.amount = amount;
        this.paymentId = paymentId;
        this.status = status;
    }

    public abstract void  capture();

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}
