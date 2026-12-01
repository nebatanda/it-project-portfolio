import java.util.Scanner;

public class Weight {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the object's mass in kilograms: ");
        double mass = keyboard.nextDouble();

        double weight = mass * 9.8;

        System.out.println("Weight: " + weight + " Newtons");

        if (weight > 1000) {
            System.out.println("The object is too heavy.");
        } else if (weight < 10) {
            System.out.println("The object is too light.");
        } else {
            System.out.println("The object's weight is within the expected range.");
        }

        keyboard.close();
    }
}
