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

    public static boolean readYesNo(String message) {
        while (true) {
            try {
                System.out.println(message);
                String value = SCANNER.nextLine();
                if (value.trim().equalsIgnoreCase("y")) {
                    return true;
                } else if (value.trim().equalsIgnoreCase("n")) {
                    return false;
                } else throw new InvalidInputException("Invalid input. Please enter 'y' or 'n'.");
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static String readString(String message) {
        while (true) {
            try {
                System.out.println(message);
                String value = SCANNER.nextLine();
                if (!value.trim().equalsIgnoreCase("")) {
                    return value.trim();
                } else throw new InvalidInputException("Invalid input. Please enter a valid string.");
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static char readChar(String message) {
        while (true) {
            try {
                System.out.println(message);
                String value = SCANNER.nextLine().trim();
                if (value.length() == 1) {
                    return value.charAt(0);
                } else throw new InvalidInputException("Invalid input. Please enter a valid char.");
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
