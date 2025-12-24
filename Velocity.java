import java.util.Scanner;
public class Velocity{
	public static void main(String[]args){
		float u,a,t;
		float v,s;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter initial velocity:");
		System.out.println("Enter acceleration:");
		System.out.println("Enter time:");
		u= sc.nextInt();
		a= sc.nextInt();
		t= sc.nextInt();
		v= u+a*t;
		s= u+a*t*t;
		System.out.println("Final Velocity: "+v);
		System.out.println("Distance Traveller: "+s);
	}
}
		
		
