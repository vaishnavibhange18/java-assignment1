import java.util.Scanner;
public class Dimensions{
	public static void main(String[]args){
		float l,b,h;	
		float sarea;
		float volume;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter length:");
		System.out.println("Enter breadth:");
		System.out.println("Enter height:");
		l= sc.nextInt();
		b= sc.nextInt();
		h= sc.nextInt();
		sarea= 2*(l*b+b*h+h*l);
		volume= l*b*h;
		System.out.println("Surface area of cuboid: "+sarea);
		System.out.println("volume of cuboid: "+volume);
	}
}