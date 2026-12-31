
package util;

import java.util.Scanner;

public class InputUtil {

    private static final Scanner scanner = new Scanner(System.in);

    public static int readInt(String message) {
        System.out.print(message);

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Please enter a number.");
            scanner.next();
            System.out.print(message);
        }

        int value = scanner.nextInt();
        scanner.nextLine();

        return value;
    }

    public static String readString(String message) {
    System.out.print(message);

    if (scanner.hasNextLine()) {
        return scanner.nextLine();
    }

    return "";
}

    public static int readPositiveInt(String message) {
        int value;

        do {
            value = readInt(message);

            if (value <= 0) {
                System.out.println("Invalid ID! Please enter a positive number.");
            }

        } while (value <= 0);

        return value;
    }

    public static String readRequiredString(String message) {
        String value;

        do {
            value = readString(message).trim();

            if (value.isEmpty()) {
                System.out.println("Input cannot be empty! Please try again.");
            }

        } while (value.isEmpty());

        return value;
    }


}