package ui;

import api.AdminResource;
import model.FreeRoom;
import model.IRoom;
import model.Room;
import model.RoomType;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AdminMenu {

    private static final AdminResource adminResource =
            AdminResource.getInstance();

    public static void adminMenu() {

        Scanner scanner = new Scanner(System.in);

        while (true) {


            System.out.println("Admin Menu");


            System.out.println("1. See all Customers");
            System.out.println("2. See all Rooms");
            System.out.println("3. See all Reservations");
            System.out.println("4. Add a Room");
            System.out.println("5. Back to Main Menu");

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

                    System.out.println(
                            adminResource.getAllCustomers()
                    );

                    break;

                case 2:

                    System.out.println(
                            adminResource.getAllRooms()
                    );

                    break;

                case 3:

                    adminResource.displayAllReservations();

                    break;

                case 4:

                    try {

                        System.out.print("Room Number: ");

                        String roomNumber =
                                scanner.nextLine();

                        System.out.print("Price: ");

                        double price =
                                Double.parseDouble(
                                        scanner.nextLine()
                                );

                        if (price < 0) {

                            throw new IllegalArgumentException(
                                    "Price cannot be negative."
                            );
                        }

                        System.out.print(
                                "Room Type (SINGLE/DOUBLE): "
                        );

                        String typeInput =
                                scanner.nextLine()
                                        .trim()
                                        .toUpperCase();

                        RoomType roomType;

                        if (typeInput.equals("SINGLE")) {

                            roomType = RoomType.SINGLE;

                        } else if (typeInput.equals("DOUBLE")) {

                            roomType = RoomType.DOUBLE;

                        } else {

                            throw new IllegalArgumentException(
                                    "Invalid room type."
                            );
                        }

                        IRoom room;

                        if (price == 0) {

                            room = new FreeRoom(
                                    roomNumber,
                                    roomType
                            );

                        } else {

                            room = new Room(
                                    roomNumber,
                                    price,
                                    roomType
                            );
                        }

                        List<IRoom> rooms =
                                new ArrayList<>();

                        rooms.add(room);

                        adminResource.addRoom(rooms);

                        System.out.println(
                                "Room added successfully."
                        );

                    } catch (Exception e) {

                        System.out.println(
                                e.getMessage()
                        );
                    }

                    break;
                case 5:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}