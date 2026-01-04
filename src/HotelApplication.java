import model.*;
import service.CustomerService;
import service.ReservationService;

import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Scanner;

public class HotelApplication {

    private static final String ADMIN_PASSWORD = "admin123";

    public static void main(String[] args) {

        CustomerService customerService = new CustomerService();
        ReservationService reservationService = new ReservationService();
        Scanner scanner = new Scanner(System.in);

        boolean exit = false;

        System.out.println("============================================");
        System.out.println("      HOTEL RESERVATION SYSTEM");
        System.out.println("============================================");

        while (!exit) {

            System.out.println("\n1. Create a customer account");
            System.out.println("2. View all rooms");
            System.out.println("3. Book a room");
            System.out.println("4. View my reservations");
            System.out.println("5. Admin menu");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice (1-6): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter your first name: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Enter your last name: ");
                    String lastName = scanner.nextLine();

                    System.out.print("Enter your email address: ");
                    String email = scanner.nextLine();

                    customerService.addCustomer(firstName, lastName, email);
                    System.out.println("Customer account created successfully.");
                    break;

                case 2:
                    Collection<Room> rooms = reservationService.getAllRooms();
                    if (rooms.isEmpty()) {
                        System.out.println("No rooms available.");
                    } else {
                        for (Room room : rooms) {
                            System.out.println(room);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter your registered email: ");
                    String bookingEmail = scanner.nextLine();

                    Customer customer = customerService.getCustomer(bookingEmail);
                    if (customer == null) {
                        System.out.println("Customer not found.");
                        break;
                    }

                    System.out.print("Enter room number: ");
                    String selectedRoomNumber = scanner.nextLine();

                    Room selectedRoom = null;
                    for (Room room : reservationService.getAllRooms()) {
                        if (room.getRoomNumber().equals(selectedRoomNumber)) {
                            selectedRoom = room;
                            break;
                        }
                    }

                    if (selectedRoom == null) {
                        System.out.println("Room not found.");
                        break;
                    }

                    try {
                        System.out.print("Enter check-in date (dd-MM-yyyy): ");
                        Date checkInDate = new SimpleDateFormat("dd-MM-yyyy")
                                .parse(scanner.nextLine());

                        System.out.print("Enter check-out date (dd-MM-yyyy): ");
                        Date checkOutDate = new SimpleDateFormat("dd-MM-yyyy")
                                .parse(scanner.nextLine());

                        reservationService.reserveRoom(
                                customer,
                                selectedRoom,
                                checkInDate,
                                checkOutDate
                        );

                        System.out.println("Room booked successfully.");
                    } catch (Exception e) {
                        System.out.println("Invalid date format.");
                    }
                    break;

                case 4:
                    System.out.print("Enter your registered email: ");
                    String viewEmail = scanner.nextLine();

                    Customer viewCustomer = customerService.getCustomer(viewEmail);
                    if (viewCustomer == null) {
                        System.out.println("Customer not found.");
                        break;
                    }

                    Collection<Reservation> reservations =
                            reservationService.getCustomerReservations(viewCustomer);

                    if (reservations.isEmpty()) {
                        System.out.println("No reservations found.");
                    } else {
                        for (Reservation reservation : reservations) {
                            System.out.println(reservation);
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter admin password: ");
                    String password = scanner.nextLine();

                    if (!password.equals(ADMIN_PASSWORD)) {
                        System.out.println("Access denied.");
                        break;
                    }

                    boolean adminBack = false;
                    while (!adminBack) {

                        System.out.println("\n1. Add a room");
                        System.out.println("2. Back to main menu");

                        System.out.print("Enter your choice: ");
                        int adminChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (adminChoice) {

                            case 1:
                                System.out.print("Enter room number: ");
                                String roomNumber = scanner.nextLine();

                                System.out.print("Enter room type (SINGLE / DOUBLE): ");
                                RoomType roomType =
                                        RoomType.valueOf(scanner.nextLine().toUpperCase());

                                System.out.print("Enter price per night: ");
                                double price = scanner.nextDouble();
                                scanner.nextLine();

                                if (price <= 0) {
                                    System.out.println("Price must be greater than zero.");
                                    break;
                                }

                                reservationService.addRoom(
                                        new Room(roomNumber, roomType, price)
                                );

                                System.out.println("Room added successfully.");
                                break;

                            case 2:
                                adminBack = true;
                                break;

                            default:
                                System.out.println("Invalid choice.");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using the system.");
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}
