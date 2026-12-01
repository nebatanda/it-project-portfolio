import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number for the multiplication table: ");
        int number = scanner.nextInt();
        printMultiplicationTable(number);
        scanner.close();
    }

    public static void printMultiplicationTable(int number) {
        System.out.println("Multiplication table for " + number + ":");
        System.out.println("----------------------------");
        for (int i = 1; i <= 10; i++) {
            int result = number * i;
            System.out.println(number + " * " + i + " = " + result);
        }
    }
}
