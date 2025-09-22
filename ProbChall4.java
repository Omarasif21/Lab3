/**
 * Program Challenge 4 — Exam Average and Letter Grade
 *
 * Reads three exam scores , computes the average as a double, formats
 * the average to one decimal using printf, and prints the letter grade using
 * an if-else-if ladder. Casting is used to avoid integer division.
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-09-21
 */
import java.util.Scanner;

public class ProbChall4 {
    public static void main(String[] args) {
        // ---- vars ----
        int s1, s2, s3;
        double avg;
        char letter;

        // ---- input ----
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter score 1: ");
        s1 = sc.nextInt();
        System.out.print("Enter score 2: ");
        s2 = sc.nextInt();
        System.out.print("Enter score 3: ");
        s3 = sc.nextInt();

        // ---- operations ----
        avg = ((double)(s1 + s2 + s3)) / 3;   // cast to force double division

        if (avg >= 90)       letter = 'A';
        else if (avg >= 80)  letter = 'B';
        else if (avg >= 70)  letter = 'C';
        else if (avg >= 60)  letter = 'D';
        else                 letter = 'F';

        // ---- output ----
        System.out.printf("%nAverage = %.1f, Letter Grade = %c%n", avg, letter);

        sc.close();
    }
}
