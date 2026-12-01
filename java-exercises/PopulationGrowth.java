import java.util.Scanner;

public class PopulationGrowth {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double startingPopulation;
        double dailyIncrease;
        int days;

        System.out.print("Enter the starting population: ");
        startingPopulation = input.nextDouble();

        while (startingPopulation < 2) {
            System.out.print("Starting population must be at least 2. Enter again: ");
            startingPopulation = input.nextDouble();
        }

        System.out.print("Enter the average daily increase as a percentage: ");
        dailyIncrease = input.nextDouble();

        while (dailyIncrease < 0) {
            System.out.print("Daily increase cannot be negative. Enter again: ");
            dailyIncrease = input.nextDouble();
        }

        System.out.print("Enter the number of days: ");
        days = input.nextInt();

        while (days < 1) {
            System.out.print("Days must be at least 1. Enter again: ");
            days = input.nextInt();
        }

        double increaseRate = dailyIncrease / 100.0;
        double population = startingPopulation;

        System.out.println("\nDay\tOrganisms");
        System.out.println("----------------");

        for (int day = 1; day <= days; day++) {
            System.out.printf("%d\t%.1f%n", day, population);
            population = population + (population * increaseRate);
        }

        input.close();
    }
}
