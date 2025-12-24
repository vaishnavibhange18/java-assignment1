import java.util.Scanner;
public class Temperature{
	public static void main(String[]args){
		double f,c,k;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter temperature in fahrnheit:");
		f= sc.nextInt();
		c= 5/9*(f-32);
		k= c+273.15;
		System.out.println("Temperature in Celsius: "+c);
		System.out.println("Temperature in Kelvin: "+k);
	}
}