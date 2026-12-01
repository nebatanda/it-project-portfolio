public class TemperatureTable {
    public static void main(String[] args) {
        System.out.printf("%-12s %s%n", "Celsius", "Fahrenheit");
        System.out.println("------------------------");
        for (int c = 0; c <= 20; c++) {
            double f = (9.0 / 5.0) * c + 32;
            System.out.printf("%-12d %.1f%n", c, f);
        }
    }
}
