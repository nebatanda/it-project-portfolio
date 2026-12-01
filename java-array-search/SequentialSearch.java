import java.util.Scanner;

public class SequentialSearch {
    public static void main(String[] args) {
        int[] numbers = {10, 89, 50, 24, 60, 1, 15};
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number to search for: ");
        int target = input.nextInt();
        int position = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                position = i;
                break;
            }
        }

        if (position != -1) {
            System.out.println("Number found at position " + position);
        } else {
            System.out.println("Number not found in array.");
        }
        input.close();
    }
}
