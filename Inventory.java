import java.util.Scanner;

//Stock available or not
class Product {
    String name;
    int stock;
    int minimum;

    String getStatus() {
        if (stock < minimum) {
            return "Restock Required";
        } else {
            return "Stock OK";
        }
    }
}

// main class
public class Inventory {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // define size and products
        int size = 5;
        Product[] products = new Product[size];

        // loop for products value require
        for (int i = 0; i < size; i++) {
            products[i] = new Product();

            System.out.println("Enter product name:"); // enter products name
            products[i].name = scan.next();

            System.out.println("Stock:");
            products[i].stock = scan.nextInt(); // if products are in stock shows stock

            System.out.println("Minimum:");
            products[i].minimum = scan.nextInt(); // if products are limited show minimum
        }

        System.out.println("\nInventory Report"); // inventory report

        for (int i = 0; i < size; i++) {
            System.out.println(products[i].name + " " + products[i].getStatus()); // shows if stock is ok or restock
                                                                                  // need
        }
    }
}