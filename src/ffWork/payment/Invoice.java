package ffWork.payment;

import ffWork.domain.user.User;
import ffWork.money.Money;
import ffWork.time.FFDateTime;

public class Invoice {
    private final String invoiceNumber;
    private final FFDateTime issueDate;
    private final User buyer;
    private final Money total;
    private final String itemDescription;

    public Invoice(String invoiceNumber, FFDateTime issueDate, User buyer, Money total, String itemDescription) {
        this.invoiceNumber = invoiceNumber;
        this.issueDate = issueDate;
        this.buyer = buyer;
        this.total = total;
        this.itemDescription = itemDescription;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "invoiceNumber='" + invoiceNumber + '\'' +
                ", issueDate=" + issueDate +
                ", buyer=" + buyer +
                ", total=" + total +
                ", itemDescription='" + itemDescription + '\'' +
                '}';
    }
}
