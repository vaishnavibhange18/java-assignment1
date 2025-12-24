import java.util.Scanner;
public class DistanceBetween{
    public static void main(String[] args) {
	double x1,y1,x2,y2;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x1: ");
        x1 = sc.nextDouble();
        System.out.print("Enter y1: ");
        y1 = sc.nextDouble();
        System.out.print("Enter x2: ");
        x2 = sc.nextDouble();
        System.out.print("Enter y2: ");
        y2 = sc.nextDouble();
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        System.out.println("Distance between the two points = " + distance);

    }
}
