import java.util.Arrays;

public class ArrayChallenge12 {
    public static void arrayStats(int[] numbers) {
        long total = 0;
        int minimum = numbers[0];
        int maximum = numbers[0];

        for (int number : numbers) {
            total += number;
            if (number < minimum) {
                minimum = number;
            }
            if (number > maximum) {
                maximum = number;
            }
        }

        double average = (double) total / numbers.length;
        System.out.println("Average = " + average);
        System.out.println("Minimum = " + minimum);
        System.out.println("Maximum = " + maximum);
    }

    public static void main(String[] args) {
        int[] numbers = {8, 3, 12, -4, 7};
        System.out.println("Data = " + Arrays.toString(numbers));
        arrayStats(numbers);
    }
}
