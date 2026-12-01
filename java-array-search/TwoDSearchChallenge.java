import java.util.Scanner;

public class TwoDSearchChallenge {
    public static void main(String[] args) {
        int[][] data = {
            {3, 6, 9, 12},
            {15, 18, 21, 24},
            {27, 30, 33, 36}
        };
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number to search for: ");
        int target = input.nextInt();
        boolean found = false;

        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++) {
                if (data[row][col] == target) {
                    System.out.println("Number found at row " + row +
                                       ", column " + col);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("Number not found in array.");
        }
        input.close();
    }
}
