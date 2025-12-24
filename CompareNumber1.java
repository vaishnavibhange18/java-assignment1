import java.util.Scanner;
public class CompareNumber{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	int num1,num2;
        System.out.print("Enter first number: ");
        num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        num2 = sc.nextInt();

        if (num1 == num2) {
            System.out.println(num1 + " is equal to " + num2);
        } else if (num1 > num2) {
            System.out.println(num1 + " is greater than " + num2);
        } else {
            System.out.println(num1 + " is smaller than " + num2);
        }
    }
}
