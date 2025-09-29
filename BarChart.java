/**
 * Bar Chart
 *
 * Generates three random ints 0–999.
 * Prints numbers and then prints bar chart with stars
 * (one star per hundred). If more than 100, prints message.
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-09-28
 */
import java.util.Random;

public class BarChart {
    public static void main(String[] args) {
        Random rand = new Random();

        int num1 = rand.nextInt(1000);
        int num2 = rand.nextInt(1000);
        int num3 = rand.nextInt(1000);

        System.out.println("Number 1 is: " + num1);
        System.out.println("Number 2 is: " + num2);
        System.out.println("Number 3 is: " + num3);

        System.out.println("\nNUMBER BAR CHART");

        printStars("Number 1", num1);
        printStars("Number 2", num2);
        printStars("Number 3", num3);
    }

    public static void printStars(String label, int num) {
        System.out.print(label + ": ");
        if (num < 100) {
            System.out.println("<100 no stars");
        } else {
            int stars = num / 100;
            for (int i = 0; i < stars; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
