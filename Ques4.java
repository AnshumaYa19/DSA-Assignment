import java.util.Scanner;

public class Ques4 {
    public static int solve(int a, int b) {
        return ((a * a * a) + (3 * a * a * b) + (3 * a * b * b) + (b * b * b));
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter a: ");
        int a = sc.nextInt();
        System.out.println("enter b: ");
        int b = sc.nextInt();
        System.out.println("Enter the value of c: ");
        int c = sc.nextInt();
        System.out.println(solve(a, b));
    }
}
