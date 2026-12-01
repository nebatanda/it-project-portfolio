import java.util.Scanner;

public class RomanNumeralSwitch {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter an integer from 1 through 5: ");
        int number = keyboard.nextInt();

        switch (number) {
            case 1:
                System.out.println("I");
                break;
            case 2:
                System.out.println("II");
                break;
            case 3:
                System.out.println("III");
                break;
            case 4:
                System.out.println("IV");
                break;
            case 5:
                System.out.println("V");
                break;
            default:
                System.out.println("Invalid number.");
        }

        keyboard.close();
    }
}
