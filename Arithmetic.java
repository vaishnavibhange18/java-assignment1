import java.util.Scanner;
public class Arithmetic{
	public static void main(String[]args){
		float a,b;
		float am,hm;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter two number:");
		a= sc.nextInt();
		b= sc.nextInt();
		am= (a+b)/2;
		hm= a*b*(a+b);
		System.out.println("Arithmetic mean: "+am);
		System.out.println("Harmonic mean: "+hm);
	}
}