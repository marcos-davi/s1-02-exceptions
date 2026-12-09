package level2.exercise1;

public class Main {

    static void main(String[] args) {

        byte byteIn = Input.readByte("Please enter a byte: ");
        System.out.println(byteIn);

        int intIn = Input.readInt("Please enter an integer: ");
        System.out.println(intIn);

        float floatIn = Input.readFloat("Please enter a float: ");
        System.out.println(floatIn);

        double doubleIn = Input.readDouble("Please enter a double: ");
        System.out.println(doubleIn);

        String stringIn = Input.readString("Please enter a string: ");
        System.out.println(stringIn);

        char charIn = Input.readChar("Please enter a char: ");
        System.out.println(charIn);

        boolean boolIn = Input.readYesNo("Please enter Y or N: ");
        System.out.println(boolIn);


    }
}
