/**
 * ValidDate — validates dates in mm/dd/yyyy format with specific messages.
 *
 * Reads a date as mm/dd/yyyy using a Scanner with '/' as the delimiter.
 * Checks month range (1..12), day range by month (30/31 rules), and leap-year
 * logic: (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0).
 * Prints either "m/d/y is a valid date." or "m/d/y is not a valid date. <why>".
 *
 * @author Omar
 * @version 1.0
 * @since 2025-09-22
 */
import java.util.Scanner;

public class ValidDate {
    public static void main(String[] args) {
        // ---- vars ----
        int mm, dd, yy;
        boolean isValid = false;
        String whyNot = "";

        // ---- input ----
        Scanner sc = new Scanner(System.in);
        sc.useDelimiter("[/\\n]+"); // split on '/' or newline
        System.out.print("Enter a date (mm/dd/yyyy): ");
        mm = sc.nextInt();
        dd = sc.nextInt();
        yy = sc.nextInt();

        // ---- operations ----
        // Basic day > 31 check (applies to any month)
        if (dd < 1) {
            whyNot = "Cannot have < 1 day in a month.";
        } else if (dd > 31) {
            whyNot = "Cannot have more than 31 days in any month.";
        } else {
            // Month-specific checks
            switch (mm) {
                // 31-day months
                case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                    isValid = (dd <= 31);
                    if (!isValid) whyNot = "Cannot have more than 31 days in any month.";
                    break;

                // 30-day months
                case 4: case 6: case 9: case 11:
                    if (dd <= 30) {
                        isValid = true;
                    } else {
                        isValid = false;
                        whyNot = "Cannot have 31 days in this month.";
                    }
                    break;

                // February
                case 2:
                    boolean leap = (yy % 4 == 0 && yy % 100 != 0) || (yy % 400 == 0);
                    if (leap) {
                        if (dd <= 29) {
                            isValid = true;
                        } else {
                            isValid = false;
                            whyNot = "Cannot have more than 30 days in a leap year.";
                        }
                    } else {
                        if (dd <= 28) {
                            isValid = true;
                        } else {
                            isValid = false;
                            // match example wording
                            whyNot = "Cannot have 29 or more days in a non-leap year.";
                        }
                    }
                    break;

                default:
                    isValid = false;
                    whyNot = "Months must be 1 to 12.";
            }
        }

        // ---- output ----
        String dateStr = mm + "/" + dd + "/" + yy;
        if (isValid) {
            System.out.println(dateStr + " is a valid date.");
        } else {
            System.out.println(dateStr + " is not a valid date. " + whyNot);
        }

        sc.close();
    }
}
