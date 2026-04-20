import java.util.Scanner;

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

public class Inventory {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int size = 5;
        Product[] products = new Product[size];

        
        for (int i = 0; i < size; i++) {
            products[i] = new Product();

            System.out.println("Enter product name:");
            products[i].name = scan.next();

            System.out.println("Stock:");
            products[i].stock = scan.nextInt();

            System.out.println("Minimum:");
            products[i].minimum = scan.nextInt();
        }

        
        System.out.println("\nInventory Report");

        for (int i = 0; i < size; i++) {
            System.out.println(products[i].name + " " + products[i].getStatus());
        }