import java.util.Scanner;
public class CharacterCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	char ch;
        System.out.print("Enter a character: ");
        ch = sc.next().charAt(0);

        if (ch >= 48 && ch <= 57) {  // ASCII 48 to 57 -> '0' to '9'
            System.out.println(ch + " is a Digit.");
        }
        else if (ch >= 65 && ch <= 90) {  // ASCII 65 to 90 -> 'A' to 'Z'
            System.out.println(ch + " is an Uppercase Alphabet.");
        }
        else if (ch >= 97 && ch <= 122) {  // ASCII 97 to 122 -> 'a' to 'z'
            System.out.println(ch + " is a Lowercase Alphabet.");
        }
        else {
            System.out.println(ch + " is a Special Character or Symbol.");
        }
    }
}
