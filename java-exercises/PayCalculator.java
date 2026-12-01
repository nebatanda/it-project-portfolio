import java.util.Scanner;

public class PayCalculator {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter hourly pay: $");
        double hourlyPay = keyboard.nextDouble();

        System.out.print("Enter hours worked per week: ");
        double hoursWorked = keyboard.nextDouble();

        double weeklyPay = hourlyPay * hoursWorked;
        double annualPay = weeklyPay * 52;
        double monthlyPay = annualPay / 12;

        System.out.printf("Weekly pay: $%.2f%n", weeklyPay);
        System.out.printf("Monthly pay: $%.2f%n", monthlyPay);
        System.out.printf("Annual pay: $%.2f%n", annualPay);

        keyboard.close();
    }
}
