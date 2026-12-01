import java.util.Scanner;

public class DailyTemperatures {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("How many days? ");
        int days = input.nextInt();

        if (days <= 0) {
            System.out.println("Enter a positive number of days.");
            input.close();
            return;
        }

        double[] temperatures = new double[days];
        for (int i = 0; i < temperatures.length; i++) {
            System.out.print("Temperature for day " + (i + 1) + ": ");
            temperatures[i] = input.nextDouble();
        }

        double total = 0;
        for (double temperature : temperatures) {
            total += temperature;
        }
        double average = total / temperatures.length;

        int aboveAverage = 0;
        for (double temperature : temperatures) {
            if (temperature > average) {
                aboveAverage++;
            }
        }

        System.out.println("Average: " + average);
        System.out.println("Days above average: " + aboveAverage);
        input.close();
    }
}
