public class TemperatureMethods {
    public static void main(String[] args) {
        System.out.println("Centigrade   Fahrenheit");
        for (int c = 0; c <= 20; c++) {
            System.out.printf("%6d       %8.1f%n", c, Fahrenheit(c));
        }
    }

    public static double Fahrenheit(double centigrade) {
        return (9.0 / 5.0) * centigrade + 32;
    }
}
