package ffWork.payment;

import ffWork.domain.booking.Booking;

interface Billable {
    Invoice toInvoice(Booking booking);
}
