import java.util.Scanner;

public class RectangleMethods {
    private static final Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {
        double length = getLength();
        double width = getWidth();
        double area = getArea(length, width);
        displayArea(length, width, area);
        keyboard.close();
    }

    public static double getLength() {
        System.out.print("Enter the rectangle's length: ");
        return keyboard.nextDouble();
    }

    public static double getWidth() {
        System.out.print("Enter the rectangle's width: ");
        return keyboard.nextDouble();
    }

    public static double getArea(double length, double width) {
        return length * width;
    }

    public static void displayArea(double length, double width, double area) {
        System.out.printf("Length: %.2f, width: %.2f, area: %.2f%n",
                          length, width, area);
    }
}
