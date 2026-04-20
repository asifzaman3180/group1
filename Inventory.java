import java.util.Scanner;

//Product class to hold a single product informetion
class Product {
    String Name_Of_product;
    int stock_Of_product;
    int minimumStock_Of_product;

    // constractor to initialize Product object
    public Product(String Name_Of_product, int stock_Of_product, int minimumStock_Of_product) {
        this.Name_Of_product = Name_Of_product;
        this.stock_Of_product = stock_Of_product;
        this.minimumStock_Of_product = minimumStock_Of_product;
    }

    // checkStatus method for calculating Restock Required or not
    public void checkStatus() {
        if (stock_Of_product < minimumStock_Of_product) {
            System.out.println(Name_Of_product + " Restock Required");
        } else {
            System.out.println(Name_Of_product + " Stock OK");
        }
    }
}

// main class
public class Inventory {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // object of each product & take input
        Product product1 = product_info();
        Product product2 = product_info();
        Product product3 = product_info();
        Product product4 = product_info();
        Product product5 = product_info();

        System.out.println("\nInventory Report");

        // print product status
        product1.checkStatus();
        product2.checkStatus();
        product3.checkStatus();
        product4.checkStatus();
        product5.checkStatus();
    }

    // method for input product informetion

    public static Product product_info() {
        System.out.println("Enter product name:");
        String Name_Of_product = scanner.next();
        System.out.println("Stock:");
        int stock_Of_product = scanner.nextInt();
        System.out.println("Minimum:");
        int minimumStock_Of_product = scanner.nextInt();

        return new Product(Name_Of_product, stock_Of_product, minimumStock_Of_product);
    }
}