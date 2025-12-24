import java.util.Scanner;
public class TestDivisible{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	int num;
        System.out.print("Enter a number: ");
        num = sc.nextInt();

        if (num % 5 == 0 && num % 7 == 0) {
            System.out.println("The number is divisible by both 5 and 7.");
        } 
        else if (num % 5 == 0 || num % 7 == 0) {
            System.out.println("The number is divisible by 5 or 7.");
        } 
        else {
            System.out.println("The number is not divisible by 5 or 7.");
        }
    }
}
