import java.util.Scanner;

public class MessageMethod {
    public static void main(String[] args) {
        String answer = getAnswer("What is your name?");
        System.out.println("Returned answer: " + answer);
    }

    public static String getAnswer(String message) {
        Scanner keyboard = new Scanner(System.in);
        System.out.println(message);
        String answer = keyboard.nextLine();
        return answer;
    }
}
