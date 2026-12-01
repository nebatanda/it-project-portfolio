import java.util.Scanner;
import java.math.BigDecimal;

public class DailyPay {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int days;
        do {
            System.out.print("Enter days worked (at least 1): ");
            while (!input.hasNextInt()) {
                System.out.println("Please enter a whole number.");
                input.next();
                System.out.print("Enter days worked (at least 1): ");
            }
            days = input.nextInt();
        } while (days < 1);

        BigDecimal pay = new BigDecimal("0.01");
        BigDecimal total = BigDecimal.ZERO;
        System.out.printf("%-8s %s%n", "Day", "Pay");
        for (int day = 1; day <= days; day++) {
            System.out.printf("%-8d $%s%n", day, pay.toPlainString());
            total = total.add(pay);
            pay = pay.multiply(BigDecimal.valueOf(2));
        }
        System.out.println("Total pay: $" + total.toPlainString());
        input.close();
    }
}
