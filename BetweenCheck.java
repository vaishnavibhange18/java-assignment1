import java.util.Scanner;
public class BetweenCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	int a,b,c;
        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        System.out.print("Enter third number: ");
        c = sc.nextInt();

        if ((a >= b && a <= c) || (a >= c && a <= b)) {
            System.out.println(a + " is between " + b + " and " + c);
        } else {
            System.out.println(a + " is NOT between " + b + " and " + c);
        }
    }
}
