import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter your current age: ");
        int age = keyboard.nextInt();

        System.out.println("In 5 years you will be " + (age + 5) + ".");
        System.out.println("In 10 years you will be " + (age + 10) + ".");
        System.out.println("In 20 years you will be " + (age + 20) + ".");

        keyboard.close();
    }
}
