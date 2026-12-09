package level2.exercise1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Input {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static byte readByte(String message) {
        while (true) {
            System.out.println(message);
            try {
                byte value = SCANNER.nextByte();
                SCANNER.nextLine(); // Limpia el salto de línea pendiente en el buffer
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Format error. Please enter a valid byte (-128 to 127).");
                SCANNER.nextLine(); // Descarta la entrada incorrecta para evitar bucle infinito
            }
        }
    }

    public static int readInt(String message) {
        while (true) {
            System.out.println(message);
            try {
                int value = SCANNER.nextInt();
                SCANNER.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Format error. Please enter a valid int.");
                SCANNER.nextLine();
            }
        }
    }

    public static float readFloat(String message) {
        while (true) {
            System.out.println(message);
            try {
                float value = SCANNER.nextFloat();
                SCANNER.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Format error. Please enter a valid float.");
                SCANNER.nextLine();
            }
        }
    }

    public static double readDouble(String message) {
        while (true) {
            System.out.println(message);
            try {
                double value = SCANNER.nextDouble();
                SCANNER.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Format error. Please enter a valid double.");
                SCANNER.nextLine();
            }
        }
    }
}
