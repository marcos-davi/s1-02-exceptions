package level2.exercise1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Input {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static byte readByte(String message) {
        while (true) {
            System.out.print(message);
            try {
                byte value = SCANNER.nextByte();
                SCANNER.nextLine();
                return value;
            } catch (InputMismatchException e) {
                SCANNER.nextLine();
                System.out.println("Invalid format. Please enter a valid byte.");
            }

        }

    }

    public static int readInt(String message) {
        while (true) {
            try {
                System.out.println(message);
                int value = SCANNER.nextInt();
                SCANNER.nextLine();
                return value;
            } catch (InputMismatchException e) {
                SCANNER.nextLine();
                System.out.println("Invalid format. Please enter a valid integer.");
            }
        }
    }

    public static float readFloat(String message) {
        while (true) {
            try {
                System.out.println(message);
                float value = SCANNER.nextFloat();
                SCANNER.nextLine();
                return value;
            } catch (InputMismatchException e) {
                SCANNER.nextLine();
                System.out.println("Invalid format. Please enter a valid float.");
            }

        }
    }

    public static double readDouble(String message) {
        while (true) {
            try {
                System.out.println(message);
                double value = SCANNER.nextDouble();
                SCANNER.nextLine();
                return value;
            } catch (InputMismatchException e) {
                SCANNER.nextLine();
                System.out.println("Invalid format. Please enter a valid double.");
            }
        }
    }

}
