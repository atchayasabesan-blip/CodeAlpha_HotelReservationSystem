package hello;

import java.util.ArrayList;
import java.util.Scanner;

public class CodeAlphatask4 {

    // Room Class
    static class Room {

        int roomNumber;
        String category;
        boolean isAvailable;

        Room(int roomNumber, String category) {
            this.roomNumber = roomNumber;
            this.category = category;
            this.isAvailable = true;
        }
    }

    // Reservation Class
    static class Reservation {

        String customerName;
        int roomNumber;
        String category;
        double amountPaid;

        Reservation(String customerName, int roomNumber, String category, double amountPaid) {
            this.customerName = customerName;
            this.roomNumber = roomNumber;
            this.category = category;
            this.amountPaid = amountPaid;
        }
    }

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> reservations = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Adding rooms
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    viewAvailableRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelReservation();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    // View available rooms
    static void viewAvailableRooms() {

        System.out.println("\nAvailable Rooms:");

        for (Room room : rooms) {

            if (room.isAvailable) {

                System.out.println(
                        "Room No: " + room.roomNumber +
                        " | Category: " + room.category);
            }
        }
    }

    // Book room
    static void bookRoom() {

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Room Category (Standard/Deluxe/Suite): ");
        String category = sc.nextLine();

        for (Room room : rooms) {

            if (room.category.equalsIgnoreCase(category)
                    && room.isAvailable) {

                double amount = payment(category);

                room.isAvailable = false;

                reservations.add(
                        new Reservation(
                                name,
                                room.roomNumber,
                                room.category,
                                amount));

                System.out.println("Room Booked Successfully!");
                System.out.println("Room Number: " + room.roomNumber);

                return;
            }
        }

        System.out.println("No Rooms Available in this Category!");
    }

    // Payment simulation
    static double payment(String category) {

        double amount = 0;

        if (category.equalsIgnoreCase("Standard")) {

            amount = 2000;

        } else if (category.equalsIgnoreCase("Deluxe")) {

            amount = 4000;

        } else if (category.equalsIgnoreCase("Suite")) {

            amount = 7000;
        }

        System.out.println("Payment Amount: Rs." + amount);
        System.out.println("Payment Successful!");

        return amount;
    }

    // Cancel reservation
    static void cancelReservation() {

        System.out.print("Enter Room Number to Cancel: ");
        int roomNo = sc.nextInt();

        Reservation foundReservation = null;

        for (Reservation res : reservations) {

            if (res.roomNumber == roomNo) {

                foundReservation = res;
                break;
            }
        }

        if (foundReservation != null) {

            reservations.remove(foundReservation);

            for (Room room : rooms) {

                if (room.roomNumber == roomNo) {

                    room.isAvailable = true;
                }
            }

            System.out.println("Reservation Cancelled Successfully!");

        } else {

            System.out.println("Reservation Not Found!");
        }
    }

    // View booking details
    static void viewBookings() {

        System.out.println("\nBooking Details:");

        if (reservations.isEmpty()) {

            System.out.println("No Reservations Found!");
            return;
        }

        for (Reservation res : reservations) {

            System.out.println("Customer Name: " + res.customerName);
            System.out.println("Room Number: " + res.roomNumber);
            System.out.println("Category: " + res.category);
            System.out.println("Amount Paid: Rs." + res.amountPaid);
            System.out.println("---------------------------");
        }
    }
}
