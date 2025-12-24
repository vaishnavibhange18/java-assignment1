import java.util.Scanner;
public class CaseConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	char ch;
        System.out.print("Enter a letter: ");
        ch = sc.next().charAt(0);

        if (ch >= 'a' && ch <= 'z') {
            char upper = (char)(ch - 'a' + 'A'); // Convert to uppercase
            System.out.println("Uppercase: " + upper);
        } 
        else if (ch >= 'A' && ch <= 'Z') {
            char lower = (char)(ch - 'A' + 'a'); // Convert to lowercase
            System.out.println("Lowercase: " + lower);
        } 
        else {
            System.out.println("Invalid input! Please enter an alphabet.");
        }
    }
}
