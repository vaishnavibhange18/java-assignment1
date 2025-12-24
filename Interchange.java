import java.util.Scanner;
public class Interchange{
	public static void main(String[]args){
		int a,b, temp;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter first number:");
		System.out.println("Enter second number:");
		a= sc.nextInt();
		b= sc.nextInt();
		temp= a;
		a= b;
		b= temp;
		System.out.println("Interchange number:");
		System.out.println("a= "+a);
		System.out.println("b= "+b);
	}
}