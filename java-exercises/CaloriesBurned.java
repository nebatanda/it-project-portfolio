public class CaloriesBurned {
    public static void main(String[] args) {
        double caloriesPerMinute = 3.9;

        for (int minutes = 10; minutes <= 30; minutes += 5) {
            double caloriesBurned = minutes * caloriesPerMinute;
            System.out.printf("%d minutes: %.1f calories burned%n",
                    minutes, caloriesBurned);
        }
    }
}
