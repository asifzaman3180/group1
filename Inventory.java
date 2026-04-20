import java.util.Scanner;

public class Inventory {


    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        String Name_Of_product1, Name_Of_product2, Name_Of_product3, Name_Of_product4, Name_Of_product5;
        int stock_Of_product1, stock_Of_product2, stock_Of_product3, stock_Of_product4, stock_Of_product5;
        int minimumStock_Of_product1, minimumStock_Of_product2, minimumStock_Of_product3, minimumStock_Of_product4, minimumStock_Of_product5;

        Name_Of_product1 = getName_Of_product();
        stock_Of_product1 = getstock_Of_product();
        minimumStock_Of_product1 = getminimumStock_Of_product();

        Name_Of_product2 = getName_Of_product();
        stock_Of_product2 = getstock_Of_product();
        minimumStock_Of_product2 = getminimumStock_Of_product();

        Name_Of_product3 = getName_Of_product();
        stock_Of_product3 = getstock_Of_product();
        minimumStock_Of_product3 = getminimumStock_Of_product();

        Name_Of_product4 = getName_Of_product();
        stock_Of_product4 = getstock_Of_product();
        minimumStock_Of_product4 = getminimumStock_Of_product();

        Name_Of_product5 = getName_Of_product();
        stock_Of_product5 = getstock_Of_product();
        minimumStock_Of_product5 = getminimumStock_Of_product();

        System.out.println("\nInventory Report");

        checkStatus(Name_Of_product1, stock_Of_product1, minimumStock_Of_product1);
        checkStatus(Name_Of_product2, stock_Of_product2, minimumStock_Of_product2);
        checkStatus(Name_Of_product3, stock_Of_product3, minimumStock_Of_product3);
        checkStatus(Name_Of_product4, stock_Of_product4, minimumStock_Of_product4);
        checkStatus(Name_Of_product5, stock_Of_product5, minimumStock_Of_product5);

    }

    public static String getName_Of_product() {
        System.out.println("Enter product name:");
        return scanner.next();
    }

    public static int getstock_Of_product() {
        System.out.println("Stock:");
        return scanner.nextInt();
    }

    public static int getminimumStock_Of_product() {
        System.out.println("Minimum:");
        return scanner.nextInt();
    }

    public static void checkStatus(String Name_Of_product, int stock_Of_product, int minimumStock_Of_product) {
        if (stock_Of_product < minimumStock_Of_product) {
            System.out.println(Name_Of_product + " Restock Required");
        } else {
            System.out.println(Name_Of_product + " Stock OK");
        }
    }
}