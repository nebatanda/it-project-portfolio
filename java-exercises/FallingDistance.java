public class FallingDistance {
    public static void main(String[] args) {
        System.out.println("Time (seconds)   Distance (meters)");
        for (int time = 1; time <= 10; time++) {
            System.out.printf("%7d          %10.1f%n",
                    time, fallingDistance(time));
        }
    }

    public static double fallingDistance(double time) {
        final double G = 9.8;
        return 0.5 * G * time * time;
    }
}
