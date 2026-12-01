import java.util.Scanner;

public class FatCalculator {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter total calories: ");
        double calories = keyboard.nextDouble();

        System.out.print("Enter fat grams: ");
        double fatGrams = keyboard.nextDouble();

        double caloriesFromFat = fatGrams * 9;

        if (caloriesFromFat > calories) {
            System.out.println("Invalid input: calories from fat cannot exceed total calories.");
        } else {
            double percentage = (caloriesFromFat / calories) * 100;

            System.out.println("Percentage of calories from fat: " + percentage + "%");

            if (percentage < 30) {
                System.out.println("This food is low in fat.");
            }
        }

        keyboard.close();
    }
}
