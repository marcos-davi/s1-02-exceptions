package level3.exercise1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleUI {
    private final Scanner scanner = new Scanner(System.in);
    private ReservationService reservationService;
    int totalRows;
    int seatsPerRow;
    boolean exit = false;



    public int readInt (String message, String fieldName){
        while (true){
            try {
                System.out.println(message);
                int value = scanner.nextInt();
                    scanner.nextLine();
                    return value;

            }catch (InputMismatchException e){
                scanner.nextLine();
                System.out.println("Invalid format. Please enter a valid " + fieldName);

            }
        }
    }



   }

