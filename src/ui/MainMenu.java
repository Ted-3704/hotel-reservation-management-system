package ui;

import api.HotelResource;
import model.IRoom;

import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Scanner;

public class MainMenu {

    private static final HotelResource hotelResource =
            HotelResource.getInstance();

    public static void mainMenu() {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\nHotel Reservation Application");

            System.out.println("1. Find and reserve a room");
            System.out.println("2. See my reservations");
            System.out.println("3. Create an account");
            System.out.println("4. Admin");
            System.out.println("5. Exit");

            System.out.print("\nPlease select a number: ");

            int choice;

            try {

                choice =
                        Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Invalid input.");
                continue;
            }

            switch (choice) {

                case 1:

                    try {

                        System.out.print("Enter email: ");
                        String email = scanner.nextLine();

                        System.out.print("Enter room number: ");
                        String roomNumber =
                                scanner.nextLine();

                        SimpleDateFormat formatter =
                                new SimpleDateFormat(
                                        "dd/MM/yyyy"
                                );

                        formatter.setLenient(false);

                        System.out.print(
                                "Check-in date (dd/MM/yyyy): "
                        );

                        Date checkIn =
                                formatter.parse(
                                        scanner.nextLine()
                                );

                        System.out.print(
                                "Check-out date (dd/MM/yyyy): "
                        );

                        Date checkOut =
                                formatter.parse(
                                        scanner.nextLine()
                                );

                        IRoom room =
                                hotelResource.getRoom(
                                        roomNumber
                                );

                        if (room == null) {

                            System.out.println(
                                    "Room not found."
                            );

                            break;
                        }

                        Collection<IRoom> availableRooms =
                                hotelResource.findARoom(
                                        checkIn,
                                        checkOut
                                );

                        // ROOM AVAILABLE
                        if (availableRooms.contains(room)) {

                            hotelResource.bookARoom(
                                    email,
                                    room,
                                    checkIn,
                                    checkOut
                            );

                            System.out.println(
                                    "Reservation successful."
                            );

                        }

                        // ROOM NOT AVAILABLE
                        else {

                            System.out.println(
                                    "Room unavailable for selected dates."
                            );

                            Collection<IRoom> alternativeRooms =
                                    hotelResource.findAlternativeRooms(
                                            checkIn,
                                            checkOut
                                    );

                            if (!alternativeRooms.isEmpty()) {

                                Date recommendedCheckIn =
                                        hotelResource
                                                .getRecommendedCheckInDate(
                                                        checkIn
                                                );

                                Date recommendedCheckOut =
                                        hotelResource
                                                .getRecommendedCheckOutDate(
                                                        checkOut
                                                );

                                SimpleDateFormat formatter2 =
                                        new SimpleDateFormat(
                                                "dd/MM/yyyy"
                                        );

                                System.out.println(
                                        "\nRecommended alternative dates:"
                                );

                                System.out.println(
                                        formatter2.format(
                                                recommendedCheckIn
                                        )
                                                + " -> "
                                                + formatter2.format(
                                                recommendedCheckOut
                                        )
                                );

                                System.out.println(
                                        "\nAvailable rooms:"
                                );

                                for (IRoom alternativeRoom :
                                        alternativeRooms) {

                                    System.out.println(
                                            alternativeRoom
                                    );
                                }

                                System.out.print(
                                        "\nWould you like to reserve a recommended room? (yes/no): "
                                );

                                String answer =
                                        scanner.nextLine();

                                if (answer.equalsIgnoreCase(
                                        "yes")) {

                                    IRoom recommendedRoom =
                                            alternativeRooms
                                                    .iterator()
                                                    .next();

                                    hotelResource.bookARoom(
                                            email,
                                            recommendedRoom,
                                            recommendedCheckIn,
                                            recommendedCheckOut
                                    );

                                    System.out.println(
                                            "Reservation successful for recommended dates."
                                    );
                                }

                            } else {

                                System.out.println(
                                        "No recommended rooms available."
                                );
                            }
                        }

                    } catch (Exception e) {

                        System.out.println(
                                e.getMessage()
                        );
                    }

                    break;

                case 2:

                    try {

                        System.out.print(
                                "Enter email: "
                        );

                        String email =
                                scanner.nextLine();

                        System.out.println(
                                hotelResource
                                        .getCustomersReservations(email)
                        );

                    } catch (Exception e) {

                        System.out.println(
                                e.getMessage()
                        );
                    }

                    break;

                case 3:

                    try {

                        System.out.print(
                                "First Name: "
                        );

                        String firstName =
                                scanner.nextLine();

                        System.out.print(
                                "Last Name: "
                        );

                        String lastName =
                                scanner.nextLine();

                        System.out.print(
                                "Email: "
                        );

                        String email =
                                scanner.nextLine();

                        hotelResource.createACustomer(
                                email,
                                firstName,
                                lastName
                        );

                        System.out.println(
                                "Account created."
                        );

                    } catch (Exception e) {

                        System.out.println(
                                e.getMessage()
                        );
                    }

                    break;

                case 4:

                    AdminMenu.adminMenu();

                    break;

                case 5:

                    System.out.println(
                            "Exiting application..."
                    );

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid choice."
                    );
            }
        }
    }
}