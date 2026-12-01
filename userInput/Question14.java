
import java.util.Scanner;

public class Question14

 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int birthYear, currentYear, age;

        System.out.print("Enter your birth year: ");
        birthYear = sc.nextInt();

        System.out.print("Enter current year: ");
        currentYear = sc.nextInt();

        age = currentYear - birthYear;

        System.out.println("Your Approximate Age = " + age);

        sc.close();
    }
}
