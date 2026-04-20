import java.util.Scanner;

public class Inventory {
    
    public static void main(String[] args) {
        Scanner scanning = new Scanner(System.in);
        Product[] products = new Product[5];

        for (int i = 0; i < products.length; i++) {
            products[i] = readProduct(scanning);
        }

        System.out.println("\nInventory Report");
        for (Product product : products) {
            product.printReport();
        }

        scanning.close();
    }

    private static Product readProduct(Scanner scanning) {
        System.out.println("Enter product name:");
        String name = scanning.next();
        System.out.println("Stock:");
        int stock = scanning.nextInt();
        System.out.println("Minimum:");
        int minimum = scanning.nextInt();
        return new Product(name, stock, minimum);
    }
}

class Product {
    private final String name;
    private final int stock;
    private final int minimum;

    public Product(String name, int stock, int minimum) {
        this.name = name;
        this.stock = stock;
        this.minimum = minimum;
    }

    public boolean isRestockRequired() {
        return stock < minimum;
    }

    public void printReport() {
        if (isRestockRequired()) {
            System.out.println(name + " Restock Required");
        } else {
            System.out.println(name + " Stock OK");
        }
    }
}
