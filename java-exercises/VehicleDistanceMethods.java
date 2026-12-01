import java.util.Scanner;

public class VehicleDistanceMethods {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double speed;
        int hours;

        while (true) {
            System.out.print("Enter speed in mph (0 or greater): ");
            if (input.hasNextDouble()) {
                speed = input.nextDouble();
                if (Double.isFinite(speed) && speed >= 0) {
                    break;
                }
            } else {
                input.next();
            }
            System.out.println("Enter a valid nonnegative speed.");
        }

        while (true) {
            System.out.print("Enter whole hours (1 or greater): ");
            if (input.hasNextInt()) {
                hours = input.nextInt();
                if (hours >= 1) {
                    break;
                }
            } else {
                input.next();
            }
            System.out.println("Enter a valid positive whole number.");
        }

        System.out.println("Hour   Distance (miles)");
        for (int hour = 1; hour <= hours; hour++) {
            System.out.printf("%4d   %10.1f%n", hour, distance(speed, hour));
        }
        input.close();
    }

    public static double distance(double speed, double time) {
        return speed * time;
    }
}
