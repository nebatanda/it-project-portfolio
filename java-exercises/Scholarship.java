import java.util.Scanner;

public class Scholarship {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter your GPA: ");
        double gpa = keyboard.nextDouble();

        System.out.print("Enter your SAT score: ");
        int sat = keyboard.nextInt();

        if (gpa >= 3.5 && sat >= 1200) {
            System.out.println("You qualify for the scholarship.");
        } else {
            System.out.println("You do not qualify.");
        }

        keyboard.close();
    }
}
