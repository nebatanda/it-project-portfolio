import java.util.Scanner;

public class RetailPrice {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the wholesale cost: $");
        double wholesaleCost = keyboard.nextDouble();
        System.out.print("Enter the markup percentage: ");
        double markupPercentage = keyboard.nextDouble();
        double retailPrice = calculateRetail(wholesaleCost, markupPercentage);
        System.out.printf("Retail price: $%.2f%n", retailPrice);
        keyboard.close();
    }

    public static double calculateRetail(double wholesaleCost,
                                         double markupPercentage) {
        return wholesaleCost + wholesaleCost * (markupPercentage / 100.0);
    }
}
