import java.util.Scanner;

public class Question15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter two integers: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        System.out.println("Addition: " + a + " + " + b + " = " + (a + b));
        System.out.println("Subtraction: " + a + " - " + b + " = " + (a - b));
        System.out.println("Multiplication: " + a + " * " + b + " = " + (a * b));

        if (b != 0) {
            System.out.println("Division: " + a + " / " + b + " = " + (a / b));
            System.out.println("Modulus: " + a + " % " + b + " = " + (a % b));
        } else {
            System.out.println("Division and modulus by zero are undefined.");
        }

        scanner.close();
    }
}
