package test;

import ffWork.domain.booking.Booking;
import ffWork.domain.booking.BookingStatus;
import ffWork.domain.resource.Desk;
import ffWork.domain.user.IndividualUser;
import ffWork.money.Money;
import ffWork.repository.*;
import ffWork.time.FFDateTime;

class repoTest {
    public static void main(String[] args) {
        BookingRepository bookingRepository = new InMemoryBookingRepository();

        IndividualUser individualUser = new IndividualUser(
                "jankowalski@email.com",
                "Jan Kowalski",
                "123");

        Desk desk = new Desk(
                "Desk 1",
                null,
                Desk.DeskType.HOT
        );

        Booking booking = new Booking(
                "Book1",
                individualUser,
                desk,
                FFDateTime.parse("2025-09-15T10:00"),
                FFDateTime.parse("2025-09-15T15:00"),
                BookingStatus.PENDING,
                Money.of("100")
        );

        bookingRepository.add(booking);

        System.out.println("Booking repo test: ");
        System.out.println(bookingRepository.findById(booking.getId()).isPresent());
        System.out.println(bookingRepository.findAll().size());


        System.out.println();


        UserRepository userRepository = new InMemoryUserRepository();

        IndividualUser individualUser2 = new IndividualUser(
                "annakowalska@email.com",
                "Anna Kowalski",
                "312");

        userRepository.add(individualUser2);

        System.out.println("User repo test: ");
        System.out.println(userRepository.findByEmail("annakowalska@email.com").isPresent());
        System.out.println(userRepository.findAll().size());


        System.out.println();


        ResourceRepository resourceRepository = new InMemoryResourceRepository();

        Desk desk1 = new Desk(
                "Desk 1",
                null,
                Desk.DeskType.HOT
        );

        resourceRepository.add(desk1);

        System.out.println("Resource repo test: ");
        System.out.println(resourceRepository.findByName("Desk 1").isPresent());
        System.out.println(resourceRepository.findAll().size());
    }
}
