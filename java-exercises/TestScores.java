public class TestScores {
    public static void main(String[] args) {
        int[] scores = {70, 60, 30, 100, 40};
        int total = 0;
        int minimum = scores[0];
        int maximum = scores[0];

        for (int score : scores) {
            total += score;
            if (score < minimum) {
                minimum = score;
            }
            if (score > maximum) {
                maximum = score;
            }
        }

        double average = (double) total / scores.length;
        System.out.println("Average: " + average);
        System.out.println("Minimum: " + minimum);
        System.out.println("Maximum: " + maximum);
    }
}
