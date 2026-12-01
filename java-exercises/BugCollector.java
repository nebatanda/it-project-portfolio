import java.util.Scanner;

public class BugCollector {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int totalBugs = 0;

        for (int day = 1; day <= 7; day++) {
            System.out.print("Enter bugs collected on day " + day + ": ");
            int bugs = input.nextInt();
            totalBugs += bugs;
        }

        System.out.println("Total bugs collected: " + totalBugs);
        input.close();
    }
}
