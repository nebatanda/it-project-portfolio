public class ArrayChallenge11 {
    public static void main(String[] args) {
        String[] scientists = {"Einstein", "Newton", "Copernicus", "Kepler"};

        System.out.println("Original order:");
        for (int i = 0; i < scientists.length; i++) {
            System.out.println(scientists[i]);
        }

        System.out.println("Reverse order:");
        for (int i = scientists.length - 1; i >= 0; i--) {
            System.out.println(scientists[i]);
        }
    }
}
