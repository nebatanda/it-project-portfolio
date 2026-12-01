import java.util.Scanner;

public class SearchChallenge13 {
    public static void main(String[] args) {
        int[] numbers = {2, 5, 2, 8, 2};
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number to count: ");
        int target = input.nextInt();
        int matches = 0;

        // Keep searching so every match is counted.
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                matches++;
            }
        }

        if (matches > 0) {
            System.out.println("Number of matches: " + matches);
        } else {
            System.out.println("No matches found.");
        }
        input.close();
    }
}
