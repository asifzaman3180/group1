import java.util.Scanner;

class Product {
    String name;
    int stock;
    int minimum;

    public Product(String name, int stock, int minimum) {
        this.name = name;
        this.stock = stock;
        this.minimum = minimum;
    }

    public void checkStock() {
        if (this.stock < this.minimum) {
            System.out.println(this.name + ": Restock Required");
        } else {
            System.out.println(this.name + ": Stock OK");
        }
    }
}

public class Inventory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product[] inventoryList = new Product[5];

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter name for the product number " + i + ":");
            String name = sc.next();
            System.out.print("Enter available stock for the product: ");
            int stock = sc.nextInt();
            System.out.print("Enter minimum stock requirement for the product:");
            int minimum = sc.nextInt();

            inventoryList[i] = new Product(name, stock, minimum);
        }

        for (Product p : inventoryList) {
            p.checkStock();
        }
        
        sc.close();
    }
}
