package ffWork.service;


import ffWork.domain.booking.Booking;
import ffWork.payment.Billable;
import ffWork.payment.Invoice;
import ffWork.time.FFDateTime;

public class BillingService implements Billable {
    private int counter = 1;


    @Override
    public Invoice toInvoice(Booking booking) {
        if (booking == null) {
            throw new IllegalArgumentException("Booking not found");
        }

        FFDateTime issueDate = FFDateTime.getCurrentDate();
        String invoiceNumber = "INV-" + issueDate.getDate() + "-" + counter;
        String itemDescription = getItemDescription(booking);

        counter++;

        return new Invoice(
                invoiceNumber,
                issueDate,
                booking.getUser(),
                booking.getCalculatedPrice(),
                itemDescription
        );
    }

    private String getItemDescription(Booking booking) {
        return String.format(
                "Reservation %s from %s to %s",
                booking.getResource().getName(),
                booking.getStart(),
                booking.getEnd()
        );
    }
}
