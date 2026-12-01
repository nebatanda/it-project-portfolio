import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("What is your name? ");
        String name = keyboard.nextLine();

        System.out.print("How old are you? ");
        int age = keyboard.nextInt();
        keyboard.nextLine();

        System.out.print("What is your major? ");
        String major = keyboard.nextLine();

        System.out.print("What is your GPA? ");
        double gpa = keyboard.nextDouble();

        System.out.println();
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Major: " + major);
        System.out.println("GPA: " + gpa);

        keyboard.close();
    }
}
