/**
 * Stars
 *
 * Asks user for max width and prints diamond pattern.
 * Uses nested loops for top and bottom halves.
 * If width is even, adds 1 to make odd.
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-09-28
 */
import java.util.Scanner;

public class Stars {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter max width: ");
        int width = sc.nextInt();

        if (width % 2 == 0) {
            width++;
        }

        int half = width / 2;

        for (int i = 0; i <= half; i++) {
            for (int s = 0; s < half - i; s++) System.out.print(" ");
            for (int star = 0; star < 2 * i + 1; star++) System.out.print("*");
            System.out.println();
        }

        for (int i = half - 1; i >= 0; i--) {
            for (int s = 0; s < half - i; s++) System.out.print(" ");
            for (int star = 0; star < 2 * i + 1; star++) System.out.print("*");
            System.out.println();
        }

        sc.close();
    }
}
