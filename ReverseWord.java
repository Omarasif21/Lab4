/**
 * Reverse Word Checker
 *
 * Reads words until "quit".
 * For each word, moves first letter to end, reverses string,
 * and checks if it equals the original word.
 * Repeats if user enters "yes".
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-09-28
 */
import java.util.Scanner;

public class ReverseWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String again;

        do {
            System.out.print("Enter words separated by a space ending with quit: ");
            String line = sc.nextLine();
            String[] words = line.split(" ");

            for (String word : words) {
                if (word.equalsIgnoreCase("quit")) break;

                String mod = word.substring(1) + word.charAt(0);

                String reversed = "";
                for (int i = mod.length() - 1; i >= 0; i--) {
                    reversed += mod.charAt(i);
                }

                if (reversed.equals(word))
                    System.out.println(word + " works");
                else
                    System.out.println(word + " does not work");
            }

            System.out.print("Enter yes to process another line? ");
            again = sc.nextLine();
        } while (again.equalsIgnoreCase("yes"));

        sc.close();
    }
}
