/**
 * Temperature Conversion
 *
 * Converts between Fahrenheit and Celsius.
 * Validates input (f/F or c/C) in a while loop.
 * Program runs in a do while loop so it allows repea
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-09-28
 */
import java.util.Scanner;

public class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String again;

        do {
            double number, result;
            char unit;
            System.out.print("Enter a number and unit (C or F): ");
            number = sc.nextDouble();
            unit = sc.next().charAt(0);
            while (unit != 'C' && unit != 'c' && unit != 'F' && unit != 'f') {
                System.out.print("Invalid unit. Enter C or F: ");
                unit = sc.next().charAt(0);
            }

            if (unit == 'F' || unit == 'f') {
                result = (number - 32) * 5.0 / 9.0;
                System.out.printf("%.1f C%n", result);
            } else {
                result = (number * 9.0 / 5.0) + 32;
                System.out.printf("%.1f F%n", result);
            }

            System.out.print("Do you want to compute another temperature? (yes/no): ");
            again = sc.next();

        } while (again.equalsIgnoreCase("yes"));

        sc.close();
    }
}
