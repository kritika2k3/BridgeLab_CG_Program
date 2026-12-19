
import java.util.Scanner;

public class NextDayCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day: ");
        int day = sc.nextInt();

        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        int daysInMonth;

        // Check leap year
        boolean leapYear = (year % 400 == 0) ||
                           (year % 4 == 0 && year % 100 != 0);

        // Find number of days in the month
        if (month == 2) {
            daysInMonth = leapYear ? 29 : 28;
        } 
        else if (month == 4 || month == 6 ||
                 month == 9 || month == 11) {
            daysInMonth = 30;
        } 
        else {
            daysInMonth = 31;
        }

        // Calculate next date
        if (day < daysInMonth) {
            day++;
        } 
        else {
            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            } 
            else {
                month++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%d%n",
                          day, month, year);

        sc.close();
    }
}
