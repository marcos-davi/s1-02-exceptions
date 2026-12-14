package level3.exercise1;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final Scanner scanner = new Scanner(System.in);
    private ReservationService reservationService;
    private boolean exit = false;

    public void start() {
        initializeCinema();
        do {
            printMenu();
            int option = readInt("Choose a menu option", " menu option");
            try {
                switch (option) {
                    case 1 -> showAllSeats();
                    case 2 -> showSeatsByPerson();
                    case 3 -> handleReserveSeat();
                    case 4 -> handleCancelSeat();
                    case 5 -> handleCancelAllByPerson();
                    case 0 -> {
                        exit = true;
                        System.out.println("Exiting cinema reservation system. Goodbye!");
                    }
                    default -> System.out.println("Invalid option. Please try again.");
                }

            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (!exit);
        scanner.close();
    }

    private void handleCancelAllByPerson() {
        String personName = readString("Enter the person's name.");
        reservationService.cancelAllByPerson(personName);
        System.out.println("All reservations cancelled for " + personName.trim() + ".");
    }

    private void handleCancelSeat() {
        int row = readInt("Enter the row.", " row number ");
        int seat = readInt("Enter the seat.", " seat number ");
        reservationService.cancelSeat(row, seat);
        System.out.println("Seat reservation cancelled successfully.");
    }

    private void handleReserveSeat() {
        int row = readInt("Enter the row.", " row number ");
        int seat = readInt("Enter the seat.", " seat number ");
        String personName = readString("Enter the person's name.");
        reservationService.reserveSeat(row, seat, personName);
        System.out.println("Seat reserved successfully.");
    }

    private void showSeatsByPerson() {
        String personName = readString("Enter the person's name");
        List<Seat> seats = reservationService.getSeatsByPerson(personName);
        if (seats.isEmpty()) {
            System.out.println("No seats found for " + personName.trim() + ".");
            return;
        }
        for (Seat seat : seats) {
            System.out.println(seat);
        }
    }

    private void showAllSeats() {
        List<Seat> seats = reservationService.getAllSeats();
        if (seats.isEmpty()) {
            System.out.println("No reserved seats at the moment.");
            return;
        }
        for (Seat seat : seats) {
            System.out.println(seat);
        }
    }

    private void initializeCinema() {
        while (true) {
            int totalRows = readInt("Enter the total number of row.", "row number");
            int seatsPerRow = readInt("Enter the number of seats per row", "seat number");
            try {
                this.reservationService = new ReservationService(totalRows, seatsPerRow);
                break;
            } catch (InvalidSeatException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- Cinema Seat Reservation ---");
        System.out.println("1. Show all reserved seats");
        System.out.println("2. Show reserved seats by person");
        System.out.println("3. Reserve a seat");
        System.out.println("4. Cancel a seat");
        System.out.println("5. Cancel all reservations by person");
        System.out.println("0. Exit");
    }


    private int readInt(String message, String fieldName) {
        while (true) {
            try {
                System.out.println(message);
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;

            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Invalid format. Please enter a valid " + fieldName);
            }
        }
    }

    private String readString(String message) {
        System.out.println(message);
        return scanner.nextLine();
    }
}




