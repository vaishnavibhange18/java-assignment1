import java.util.Scanner;
public class EvenOrOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	int num;
        System.out.print("Enter a number: ");
        num = sc.nextInt();
        
        if (num % 2 == 0) {
            System.out.println("The number is even:");
        } else {
            System.out.println("The number is odd:");
        }
        String result = (num % 2 == 0) ? "even" : "odd";
        System.out.println("Using conditional operator: The number is " + result + ".");

    }
}
