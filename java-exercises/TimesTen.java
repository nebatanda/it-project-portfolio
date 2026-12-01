import java.util.Scanner;

public class TimesTen {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double number = input.nextDouble();
        System.out.println("Ten times the number: " + timesTen(number));
        input.close();
    }

    public static double timesTen(double number) {
        return number * 10;
    }
}
