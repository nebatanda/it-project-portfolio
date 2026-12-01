import java.util.Scanner;

public class InputValidation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        if (!input.hasNextInt()) {
            System.out.println("Please rerun the program and enter a whole number.");
            return;
        }

        int number = input.nextInt();
        if (number >= 1 && number <= 100) {
            System.out.println(number + " is in the range of 1 to 100.");
        } else {
            System.out.println("Number is outside the range. Please rerun the program.");
        }
    }
}
