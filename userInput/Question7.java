//7. **Swap Without Third Variable:** Swap two integer variables without using a third variable.

public class Question7 {
    public static void main(String[] args) {
        int a = 10, b = 20;

        System.out.println("Before swapping:");
        System.out.println("a = " + a + ", b = " + b);

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After swapping:");
        System.out.println("a = " + a + ", b = " + b);
    }
}