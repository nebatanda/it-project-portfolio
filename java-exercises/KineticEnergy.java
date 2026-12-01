import java.util.Scanner;

public class KineticEnergy {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the mass in kilograms: ");
        double mass = keyboard.nextDouble();
        System.out.print("Enter the velocity in meters per second: ");
        double velocity = keyboard.nextDouble();
        double energy = kineticEnergy(mass, velocity);
        System.out.printf("Kinetic energy: %.2f J%n", energy);
        keyboard.close();
    }

    public static double kineticEnergy(double mass, double velocity) {
        return 0.5 * mass * velocity * velocity;
    }
}
