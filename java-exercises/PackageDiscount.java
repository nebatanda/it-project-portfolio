import java.util.Scanner;

public class PackageDiscount {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        final double PRICE = 99.00;

        System.out.print("Enter the number of packages purchased: ");
        int quantity = keyboard.nextInt();

        double discountRate;

        if (quantity >= 100) {
            discountRate = 0.50;
        } else if (quantity >= 50) {
            discountRate = 0.40;
        } else if (quantity >= 20) {
            discountRate = 0.30;
        } else if (quantity >= 10) {
            discountRate = 0.20;
        } else {
            discountRate = 0.0;
        }

        double originalCost = quantity * PRICE;
        double discountAmount = originalCost * discountRate;
        double finalCost = originalCost - discountAmount;

        System.out.println("Number of packages: " + quantity);
        System.out.printf("Original cost: $%.2f%n", originalCost);
        System.out.printf("Discount: %.0f%%%n", discountRate * 100);
        System.out.printf("Discount amount: $%.2f%n", discountAmount);
        System.out.printf("Final cost: $%.2f%n", finalCost);

        keyboard.close();
    }
}
