import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        a = a + b; // a holds the total
        b = a - b; // b becomes the old a
        a = a - b; // a becomes the old b
        System.out.println("After swapping: a = " + a + ", b = " + b);
    }
}
