import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {
        Scanner scanning = new Scanner(System.in);

        String[] products = new String[5];
        int[] stocks = new int[5];
        int[] minimums = new int[5];

        for (int i = 0; i < products.length; i++) {
            readProduct(scanning, products, stocks, minimums, i);
        }

        System.out.println("\nInventory Report");
        for (int i = 0; i < products.length; i++) {
            printReport(products[i], stocks[i], minimums[i]);
        }

        scanning.close();
    }

    private static void readProduct(Scanner scanning, String[] products, int[] stocks, int[] minimums, int index) {
        System.out.println("Enter product name:");
        products[index] = scanning.next();
        System.out.println("Stock:");
        stocks[index] = scanning.nextInt();
        System.out.println("Minimum:");
        minimums[index] = scanning.nextInt();
    }

    private static void printReport(String product, int stock, int minimum) {
        if (stock < minimum) {
            System.out.println(product + " Restock Required");
        } else {
            System.out.println(product + " Stock OK");
        }
    }
}
