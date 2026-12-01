import java.util.Scanner;

public class CompareArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] first = new int[4];
        int[] second = new int[4];

        readArray(input, first, 1);
        readArray(input, second, 2);

        if (sameValues(first, second)) {
            System.out.println("Arrays are the same.");
        } else {
            System.out.println("Arrays are different.");
        }
    }

    private static void readArray(Scanner input, int[] array, int label) {
        System.out.println("Enter four integers for Array " + label + ":");
        for (int i = 0; i < array.length; i++) {
            array[i] = input.nextInt();
        }
    }

    private static boolean sameValues(int[] first, int[] second) {
        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) {
                return false;
            }
        }
        return true;
    }
}
