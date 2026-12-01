import java.util.Scanner;

public class WeekdaySwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a day of the week: ");
        String day = input.nextLine().trim();

        switch (day.toLowerCase()) {
            case "saturday":
            case "sunday":
                System.out.println(day + " is a weekend day.");
                break;
            case "monday":
            case "tuesday":
            case "wednesday":
            case "thursday":
            case "friday":
                System.out.println(day + " is a weekday.");
                break;
            default:
                System.out.println("Invalid day. Please enter a day of the week.");
        }
    }
}
