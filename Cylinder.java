import java.util.Scanner;
public class Cylinder{
     public static void main(String[]args){
	float r,h;
	double sarea;
	double volume;
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter the radius of cylinder:");
	System.out.println("Enter the height of cylinder:");
	r= sc.nextInt();
	h= sc.nextInt();
	sarea= 2*3.14*r;
	volume= 3.14*r*r*h;
	System.out.println("Surface Area of Cylinder= "+sarea);
	System.out.println("Volume of Cylinder= "+volume);
     }
}