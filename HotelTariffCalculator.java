
import java.util.Scanner;

public class HotelTariffCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter room type (S/D/U): ");
        char room = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter number of nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak season? (true/false): ");
        boolean peak = sc.nextBoolean();

        System.out.print("Weekend? (true/false): ");
        boolean weekend = sc.nextBoolean();

        System.out.print("Breakfast? (true/false): ");
        boolean breakfast = sc.nextBoolean();

        double baseRate = 0;

               if (room == 'S') {
            baseRate = 2500;
        }
        else if (room == 'D') {
            baseRate = 4000;
        }
        else if (room == 'U') {
            baseRate = 7000;
        }
        else {
            System.out.println("Invalid room type");
            sc.close();
            return;
        }

        
        if (peak) {
            baseRate = baseRate + (baseRate * 0.25);
        }

        
        if (weekend) {
            baseRate = baseRate + 500;
        }

       
        if (breakfast) {
            baseRate = baseRate + 350;
        }

        double total = baseRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", baseRate);
        System.out.printf("3-Night Total: Rs %.2f%n", total);

        sc.close();
    }
}
