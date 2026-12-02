
import java.util.Scanner;

public class Square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        double a = sc.nextDouble();
        double b = a * a;
        System.out.println("Area of the square: " + b);
        sc.close();
    }
}
