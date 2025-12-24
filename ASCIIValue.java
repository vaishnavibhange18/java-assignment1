import java.util.Scanner;
public class ASCIIValue{
	public static void main(String[]args){
		char ch;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the character:");
		ch= sc.next().charAt(0);
		int ascii= (int)ch;
		System.out.println("ASCII value of: " +ch+ " = "+ascii);
	}
}