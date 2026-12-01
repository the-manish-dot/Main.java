
import java.util.Scanner;

public class Question12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double basic, hra, da, gross;

        System.out.print("Enter Basic Salary: ");
        basic = sc.nextDouble();

        System.out.print("Enter House Rent Allowance (HRA): ");
        hra = sc.nextDouble();

        System.out.print("Enter Dearness Allowance (DA): ");
        da = sc.nextDouble();

        gross = basic + hra + da;

        System.out.println("Gross Salary = " + gross);

        sc.close();
    }
}
