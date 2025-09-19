package Numbers;

import java.util.Scanner;

public class DayOfWeekManual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // take input
        System.out.print("Enter day (1-31): ");
        int d = sc.nextInt();
        System.out.print("Enter month (1-12): ");
        int m = sc.nextInt();
        System.out.print("Enter year: ");
        int y = sc.nextInt();

        // If month is Jan or Feb, treat them as 13 and 14 of previous year
        if (m == 1) {
            m = 13;
            y--;
        } else if (m == 2) {
            m = 14;
            y--;
        }

        int q = d;
        int k = y % 100;      // year of the century
        int j = y / 100;      // zero-based century

        // Zeller's Congruence formula
        int h = (q + (13 * (m + 1)) / 5 + k + (k / 4) + (j / 4) + (5 * j)) % 7;

        // h = 0 → Saturday, 1 → Sunday, 2 → Monday, ..., 6 → Friday
        String[] days = {"Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};

        System.out.println("Day of the week is: " + days[h]);
    }
}

