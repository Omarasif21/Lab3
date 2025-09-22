/**
 * Program Challenge 1 — Number to Word
 *
 * Asks the user for an integer and prints ONE/TWO/THREE for inputs 1..3.
 * Also includes a default branch for any integer outside 1..3. Uses break to avoid
 * fall through.
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-09-21
 */
import java.util.Scanner;

public class ProbChall1 {
    public static void main(String[] args) {
        // ---- vars ----
        int n;

        // ---- input (Scanner) ----
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer 1..3: ");
        n = sc.nextInt();

        // ---- operations + output (switch) ----
        switch (n) {
            case 1:
                System.out.println("ONE");
                break;
            case 2:
                System.out.println("TWO");
                break;
            case 3:
                System.out.println("THREE");
                break;
            default:
                System.out.println("Invalid: please enter 1..3");
        }
        sc.close();
    }
}
