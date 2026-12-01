import java.util.Arrays;

public class ArrayMaximum {
    public static int arrayMax(int[] numbers) {
        int maximum = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maximum) {
                maximum = numbers[i];
            }
        }
        return maximum;
    }

    public static void main(String[] args) {
        int[][] tests = {{8, 3, 12, -4, 7}, {-5, -2, -10}, {-4}};
        for (int[] numbers : tests) {
            System.out.println(Arrays.toString(numbers)
                    + " -> Maximum = " + arrayMax(numbers));
        }
    }
}
