import java.util.Scanner;

public class VehicleDistance {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double speed;
        int hours;

        System.out.print("Enter the vehicle speed in mph: ");
        speed = input.nextDouble();

        while (speed < 0) {
            System.out.print("Speed cannot be negative. Enter the speed again: ");
            speed = input.nextDouble();
        }

        System.out.print("Enter the number of hours traveled: ");
        hours = input.nextInt();

        while (hours < 1) {
            System.out.print("Hours must be at least 1. Enter the hours again: ");
            hours = input.nextInt();
        }

        System.out.println("\nHours\tDistance");
        System.out.println("----------------");

        for (int hour = 1; hour <= hours; hour++) {
            double distance = speed * hour;
            System.out.printf("%d\t%.1f%n", hour, distance);
        }

        input.close();
    }
}
