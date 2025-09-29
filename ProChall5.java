/**
 * Prog Challenge 5
 *
 * Reads a string and a character counts occurrences of the char in the string
 * using a for loop accumulator
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-09-28
 */
import java.util.Scanner;

public class ProChall5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        System.out.print("Enter a character to search for: ");
        char ch = sc.nextLine().trim().charAt(0);

        int count = 0;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == ch) {
                count++;
            }
        }

        System.out.println("The character '" + ch + "' appears " + count + " times.");

        sc.close();
    }
}
