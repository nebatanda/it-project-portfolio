public class MethodChallenge9 {
    public static void main(String[] args) {
        double firstPrice = calculateRetail(5.0, 100.0);
        double secondPrice = calculateRetail(20.0, 25.0);
        System.out.printf("Item 1 ($5.00 wholesale, 100%% markup): $%.2f%n",
                          firstPrice);
        System.out.printf("Item 2 ($20.00 wholesale, 25%% markup): $%.2f%n",
                          secondPrice);
    }

    public static double calculateRetail(double wholesaleCost,
                                         double markupPercentage) {
        return wholesaleCost + wholesaleCost * (markupPercentage / 100.0);
    }
}
