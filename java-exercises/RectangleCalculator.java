import java.util.Scanner;

public class RectangleCalculator {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the length: ");
        double length = keyboard.nextDouble();

        System.out.print("Enter the width: ");
        double width = keyboard.nextDouble();

        double area = length * width;
        double perimeter = 2 * (length + width);
        double diagonal = Math.sqrt(length * length + width * width);

        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
        System.out.println("Diagonal: " + diagonal);

        keyboard.close();
    }
}
