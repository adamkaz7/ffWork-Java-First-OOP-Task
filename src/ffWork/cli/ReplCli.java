package ffWork.cli;

import ffWork.domain.booking.Booking;
import ffWork.domain.resource.Desk;
import ffWork.domain.resource.Device;
import ffWork.domain.resource.Resource;
import ffWork.domain.resource.Room;
import ffWork.domain.user.CompanyUser;
import ffWork.domain.user.IndividualUser;
import ffWork.domain.user.User;
import ffWork.money.Money;
import ffWork.payment.CardPayment;
import ffWork.payment.Invoice;
import ffWork.payment.Payment;
import ffWork.pricing.HappyHoursPricing;
import ffWork.pricing.StandardPricing;
import ffWork.repository.ResourceRepository;
import ffWork.repository.UserRepository;
import ffWork.service.BillingService;
import ffWork.service.BookingService;
import ffWork.service.PaymentService;
import ffWork.time.FFDateTime;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class ReplCli {
    private final BookingService bookingService;
    private final PaymentService paymentService;
    private final BillingService billingService;

    private final UserRepository userRepository;
    private final ResourceRepository resourceRepository;

    public ReplCli(BookingService bookingService, PaymentService paymentService, BillingService billingService,
                   UserRepository userRepository, ResourceRepository resourceRepository) {
        this.bookingService = bookingService;
        this.paymentService = paymentService;
        this.billingService = billingService;
        this.userRepository = userRepository;
        this.resourceRepository = resourceRepository;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome! ffWork CLI started. Type HELP to see commands.");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }


            String[] commandParts = parseInput(input);
            String command = commandParts[0].toUpperCase();

            if (command.equals("QUIT")) {
                System.out.println("OK: GoodBye!");
                break;
            }

            try {
                handleCommand(command, commandParts);
            } catch (Exception exception) {
                System.out.println("ERROR: " + exception.getMessage());
            }
        }

        scanner.close();
    }

    private void handleCommand(String command, String[] commandParts) {
        switch (command) {
            case "HELP" -> printHelp();

            case "ADD_USER" -> handleAddUser(commandParts);
            case "LIST_USERS" -> handleListUsers();

            case "ADD_ROOM", "ADD_DESK", "ADD_DEVICE" -> handleAddResource(commandParts);
            case "LIST_RESOURCES" -> handleListResources();

            case "BOOK" -> handleBook(commandParts);
            case "CONFIRM" -> handleConfirm(commandParts);
            case "CANCEL" -> handleCancel(commandParts);
            case "LIST_BOOKINGS" -> handleListBookings();

            case "SET_PRICING" -> handleSetPricing(commandParts);

            case "PAY" -> handlePay(commandParts);
            case "INVOICE" -> handleInvoice(commandParts);

            default -> throw new  IllegalArgumentException("Unknown command: " + command);
        }
    }

    private void handleAddUser(String[] commandParts) {
        if (commandParts.length < 4) {
            throw new IllegalArgumentException(
                    "Usage: ADD_USER INDIVIDUAL <email> <displayName> OR ADD_USER COMPANY <email> <companyName> <nip>"
            );
        }

        String userType = commandParts[1].toUpperCase();
        String email = commandParts[2];
        String displayName = commandParts[3];

        if (userType.equals("INDIVIDUAL")) {
            IndividualUser user;

            if (commandParts.length >= 5) {
                String studentId = commandParts[4];
                user = new IndividualUser(email, displayName, studentId);
            } else {
                user = new IndividualUser(email, displayName);
            }

            userRepository.add(user);

            System.out.println("OK: Added individual user " + displayName);

            return;
        }

        if (userType.equals("COMPANY")) {

            if (commandParts.length < 5) {
                throw new IllegalArgumentException(
                        "Usage: ADD_USER COMPANY <email> <companyName> <nip>"
                );
            }

            String companyName = commandParts[3];
            String taxId = commandParts[4];

            CompanyUser user = new CompanyUser(email, displayName, companyName, taxId);
            userRepository.add(user);

            System.out.println("OK: Added company user " + displayName);
            return;
        }
        throw new IllegalArgumentException("Unknown user type: " + userType);
    }

    private void handleListUsers() {
        System.out.println("OK: Listing users:");
        userRepository.findAll().forEach(System.out::println);
    }


    private void handleAddResource(String[] commandParts) {
        if (commandParts.length < 4) {
            throw new IllegalArgumentException("ADD_ROOM <name> <seats> <hourlyRate> " +
                    "OR ADD_DESK <name> <hot|fixed> <hourlyRate> " +
                    "OR ADD_DEVICE <name> <quantity> <hourlyRate>");
        }

        String command = commandParts[0].toUpperCase();
        String name = commandParts[1];

        switch (command) {
            case "ADD_ROOM" -> {
                int seats = Integer.parseInt(commandParts[2]);
                Money hourlyRate = Money.of(commandParts[3]);

                Set<String> equipment = Set.of();

                Room room = new Room(name, hourlyRate, seats, equipment);

                resourceRepository.add(room);

                System.out.println("OK: Added room " + name);

            }
            case "ADD_DESK" -> {
                String deskTypeText = commandParts[2].toUpperCase();
                Money hourlyRate = Money.of(commandParts[3]);

                Desk.DeskType deskType;

                if (deskTypeText.equals("HOT")) {
                    deskType = Desk.DeskType.HOT;
                } else if (deskTypeText.equals("FIXED")) {
                    deskType = Desk.DeskType.FIXED;
                } else {
                    throw new IllegalArgumentException("Desk type needs to be HOT or FIXED");
                }

                Desk desk = new Desk(name, hourlyRate, deskType);

                resourceRepository.add(desk);

                System.out.println("OK: Added desk " + name);

            }
            case "ADD_DEVICE" -> {
                int quantity = Integer.parseInt(commandParts[2]);
                Money hourlyRate = Money.of(commandParts[3]);

                Device device = new Device(name, hourlyRate, quantity);

                resourceRepository.add(device);

                System.out.println("OK: Added device " + name);
            }
            default -> throw new IllegalArgumentException("Unknown resource command: " + command);
        }
    }

    private void handleListResources() {
        System.out.println("OK: Listing resources:");
        resourceRepository.findAll().forEach(System.out::println);
    }



    private void handleBook(String[] commandParts) {
        if (commandParts.length < 5) {
            throw new IllegalArgumentException(
                    "Usage: BOOK <userEmail> <resourceName> <startIso> <endIso|durationMinutes>"
            );
        }

        String userEmail = commandParts[1];
        String resourceName = commandParts[2];

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userEmail));

        Resource resource = resourceRepository.findByName(resourceName)
                .orElseThrow(() -> new IllegalArgumentException("Resource not found: " + resourceName));

        FFDateTime start = FFDateTime.parse(commandParts[3]);
        Booking booking;

        try {
            int durationMinutes = Integer.parseInt(commandParts[4]);
            booking = bookingService.book(user, resource, start, durationMinutes);
        } catch (NumberFormatException exception) {
            FFDateTime end = FFDateTime.parse(commandParts[4]);
            booking = bookingService.book(user, resource, start, end);
        }

        System.out.println("OK: Created booking " + booking.getId() + " Price: " + booking.getCalculatedPrice());
    }

    private void handleConfirm(String[] commandParts) {
        if (commandParts.length < 2) {
            throw new IllegalArgumentException("Usage: CONFIRM <bookingId>");
        }

        String bookingId = commandParts[1];
        bookingService.confirm(bookingId);

        System.out.println("OK: Booking " + bookingId + " confirmed.");
    }

    private void handleCancel(String[] commandParts) {
        if (commandParts.length < 2) {
            throw new IllegalArgumentException("Usage: CANCEL <bookingId>");
        }

        String bookingId = commandParts[1];
        bookingService.cancel(bookingId);

        System.out.println("OK: Booking " + bookingId + " cancelled.");
    }

    private void handleListBookings() {
        System.out.println("OK: Listing bookings:");
        bookingService.list().forEach(System.out::println);
    }



    private void handleSetPricing(String[] commandParts) {
        if (commandParts.length < 2) {
            throw new IllegalArgumentException("Usage: SET_PRICING STANDARD|HAPPY_HOURS");
        }

        String policyName = commandParts[1].toUpperCase();

        if (policyName.equals("STANDARD")) {
            bookingService.setPricingPolicy(new StandardPricing());
            System.out.println("OK: Pricing policy set to STANDARD");
        } else if (policyName.equals("HAPPY_HOURS")) {
            bookingService.setPricingPolicy(new HappyHoursPricing());
            System.out.println("OK: Pricing policy set to HAPPY_HOURS");
        } else {
            throw new IllegalArgumentException("Unknown pricing policy: " + policyName);
        }
    }



    private void handlePay(String[] commandParts) {
        if (commandParts.length < 4) {
            throw new IllegalArgumentException("Usage: PAY <bookingId> CARD <last4Numbers>");
        }

        String bookingId = commandParts[1];
        String paymentMethod = commandParts[2].toUpperCase();
        String lastFourCardNumbers = commandParts[3];

        if (!paymentMethod.equals("CARD")) {
            throw new IllegalArgumentException("Only CARD payment");
        }

        Payment payment = paymentService.pay(bookingId, lastFourCardNumbers);

        if (payment instanceof CardPayment cardPayment) {
            System.out.println(
                    "OK: Payment captured method CARD | last 4 card numbers: " + cardPayment.getLastFourCardNumbers()
            );
        } else {
            System.out.println("OK: Payment captured " + payment);
        }
    }

    private void handleInvoice(String[] commandParts) {
        if (commandParts.length < 2) {
            throw new IllegalArgumentException("Usage: INVOICE <bookingId>");
        }

        String bookingId = commandParts[1];
        Booking booking = null;

        for (Booking currentBooking : bookingService.list()) {
            if (currentBooking.getId().equals(bookingId)) {
                booking = currentBooking;
                break;
            }
        }

        if (booking == null) {
            throw new IllegalArgumentException("Booking not found: " + bookingId);
        }

        Invoice invoice = billingService.toInvoice(booking);
        System.out.println("OK: Invoice created " + invoice);
    }



    private String[] parseInput(String input) {
        List<String> parsedCommandParts = new ArrayList<>();

        StringBuilder builder = new StringBuilder();

        boolean insideQuotes = false;

        for (int index = 0; index < input.length(); index++) {
            char currentCharacter = input.charAt(index);

            if (currentCharacter == '"') {
                insideQuotes = !insideQuotes;
            } else if (currentCharacter == ' ' && !insideQuotes) {
                if (!builder.isEmpty()) {
                    parsedCommandParts.add(builder.toString());
                    builder.setLength(0);
                }
            } else {
                builder.append(currentCharacter);
            }
        }

        if (!builder.isEmpty()) {
            parsedCommandParts.add(builder.toString());
        }

        return parsedCommandParts.toArray(new String[0]);
    }

    private void printHelp() {
        System.out.println("Available commands: ");
        System.out.println("> HELP");
        System.out.println("> QUIT");
        System.out.println();

        System.out.println("Users: ");
        System.out.println("> ADD_USER INDIVIDUAL <email> <fullName> optional: <studentId>");
        System.out.println("> ADD_USER COMPANY <email> <companyName> <nip>");
        System.out.println("> LIST_USERS");
        System.out.println();

        System.out.println("Resources: ");
        System.out.println("> ADD_ROOM <name> <seats> <hourlyRate>");
        System.out.println("> ADD_DESK <name> <hot|fixed> <hourlyRate>");
        System.out.println("> ADD_DEVICE <name> <quantity> <hourlyRate>");
        System.out.println("> LIST_RESOURCES");
        System.out.println();

        System.out.println("Bookings: ");
        System.out.println("> BOOK <userEmail> <resourceName> <startIso> <endIso>");
        System.out.println("> BOOK <userEmail> <resourceName> <startIso> <durationMinutes>");
        System.out.println("> CONFIRM <bookingId>");
        System.out.println("> CANCEL <bookingId>");
        System.out.println("> LIST_BOOKINGS");
        System.out.println();

        System.out.println("Pricing: ");
        System.out.println("> SET_PRICING STANDARD|HAPPY_HOURS");

        System.out.println("Payments and invoices: ");
        System.out.println("> PAY <bookingId> CARD <last4Numbers>");
        System.out.println("> INVOICE <bookingId>");
    }
}
