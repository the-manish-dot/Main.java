
import java.util.Scanner;

class Enter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = input.nextLine();

        System.out.println("Enter your age:");
        int age = input.nextInt();

        System.out.println("Enter your favourite letter:");
        char favLetter = input.next().charAt(0);

        System.out.println("Does the sun rise from the west?");
        boolean answer = input.nextBoolean();

        System.out.println("\nYour name is: " + name);
        System.out.println("Your age is: " + age);
        System.out.println("Your favourite letter is: " + favLetter);
        System.out.println("Your answer is: " + answer);

        input.close();
    }
}
