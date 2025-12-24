import java.util.Scanner;
public class ProfitOrLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	double costPrice,sellingPrice;
        System.out.print("Enter Cost Price: ");
        costPrice = sc.nextDouble();

        System.out.print("Enter Selling Price: ");
        sellingPrice = sc.nextDouble();

        if (sellingPrice > costPrice) {
            double profit = sellingPrice - costPrice;
            System.out.println("Profit made: " + profit);
        } else if (sellingPrice < costPrice) {
            double loss = costPrice - sellingPrice;
            System.out.println("Loss incurred: " + loss);
        } else {
            System.out.println("No profit, no loss.");
        }
    }
}
