import java.util.Scanner;

public class WeekdayIfElse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a day of the week: ");
        String day = input.nextLine().trim();

        if (day.equalsIgnoreCase("Saturday") || day.equalsIgnoreCase("Sunday")) {
            System.out.println(day + " is a weekend day.");
        } else if (day.equalsIgnoreCase("Monday") || day.equalsIgnoreCase("Tuesday")
                || day.equalsIgnoreCase("Wednesday") || day.equalsIgnoreCase("Thursday")
                || day.equalsIgnoreCase("Friday")) {
            System.out.println(day + " is a weekday.");
        } else {
            System.out.println("Invalid day. Please enter a day of the week.");
        }
    }
}
