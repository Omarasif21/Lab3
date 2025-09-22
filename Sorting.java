/**
 * Sorting — display three non-negative integers in increasing order.
 *
 * Reads n1, n2, n3 uses nested ifs only (no arrays/sort helpers) to compute
 * min, mid, max, then prints them in the ascending order.
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-09-21
 */
import java.util.Scanner;

public class Sorting {
    public static void main(String[] args) {
        // ---- vars ----
        int n1, n2, n3;
        int min, mid, max;

        // ---- input ----
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n1: ");
        n1 = sc.nextInt();
        System.out.print("Enter n2: ");
        n2 = sc.nextInt();
        System.out.print("Enter n3: ");
        n3 = sc.nextInt();

        // ---- operations (nested ifs per hint) ----
        if (n1 <= n2 && n1 <= n3) {
            min = n1;
            if (n2 <= n3) { mid = n2; max = n3; }
            else          { mid = n3; max = n2; }
        } else if (n2 <= n1 && n2 <= n3) {
            min = n2;
            if (n1 <= n3) { mid = n1; max = n3; }
            else          { mid = n3; max = n1; }
        } else {
            min = n3;
            if (n1 <= n2) { mid = n1; max = n2; }
            else          { mid = n2; max = n1; }
        }

        // ---- output ----
        System.out.println("\nIncreasing order: " + min + ", " + mid + ", " + max);

        sc.close();
    }
}
