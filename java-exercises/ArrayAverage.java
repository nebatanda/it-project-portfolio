import java.util.Arrays;

public class ArrayAverage {
    public static double arrayAvg(int[] numbers) {
        long total = 0;
        for (int number : numbers) {
            total += number;
        }
        return (double) total / numbers.length;
    }

    public static void main(String[] args) {
        int[][] tests = {
            {10, 20, 30}, {5, 5, 5, 5}, {1, 2, 3, 4, 5}, {-2, 3}
        };
        for (int[] numbers : tests) {
            System.out.println(Arrays.toString(numbers)
                    + " -> Average = " + arrayAvg(numbers));
        }
    }
}
