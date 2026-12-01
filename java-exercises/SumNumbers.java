import java.util.Scanner;

public class SumNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        int counter = 1;
        int sum = 0;

        System.out.print("Enter a positive, nonzero integer: ");
        number = input.nextInt();

        while (number <= 0) {
            System.out.print("Invalid input. Enter a number greater than 0: ");
            number = input.nextInt();
        }

        while (counter <= number) {
            sum += counter;
            counter++;
        }

        System.out.println("The sum from 1 to " + number + " is " + sum + ".");

        input.close();
    }
}
