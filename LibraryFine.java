import java.util.Scanner;
public class LibraryFine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of days the book is late: ");
        int daysLate = sc.nextInt();

        int fine;

        if (daysLate < 0) {
            System.out.println("Invalid input! Days cannot be negative.");
        } else if (daysLate < 5) {
            fine = 10; 
            System.out.println("Fine: Rs " + fine);
        } else if (daysLate <= 10) {
            fine = 50; 
            System.out.println("Fine: Rs " + fine);
        } else {
            fine = 100; 
            System.out.println("Fine: Rs " + fine);
        }
    }
}
