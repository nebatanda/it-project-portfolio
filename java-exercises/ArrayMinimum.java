import java.util.Arrays;

public class ArrayMinimum {
    public static int arrayMin(int[] numbers) {
        int minimum = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < minimum) {
                minimum = numbers[i];
            }
        }
        return minimum;
    }

    public static void main(String[] args) {
        int[][] tests = {{8, 3, 12, -4, 7}, {-5, -2, -10}, {6}};
        for (int[] numbers : tests) {
            System.out.println(Arrays.toString(numbers)
                    + " -> Minimum = " + arrayMin(numbers));
        }
    }
}
