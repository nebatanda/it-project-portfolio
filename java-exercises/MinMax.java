import java.util.Scanner;

public class MinMax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter integers (-99 to stop):");
        int number = input.nextInt();

        if (number == -99) {
            System.out.println("No data values were entered.");
        } else {
            int smallest = number;
            int largest = number;
            while (number != -99) {
                if (number < smallest) smallest = number;
                if (number > largest) largest = number;
                number = input.nextInt();
            }
            System.out.println("Largest = " + largest);
            System.out.println("Smallest = " + smallest);
        }
        input.close();
    }
}
