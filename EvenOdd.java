import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        // An even number leaves no remainder when divided by 2
        System.out.println(n + (n % 2 == 0 ? " is even" : " is odd"));
    }
}
