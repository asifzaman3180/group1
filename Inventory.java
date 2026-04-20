import java.util.Scanner;

//created a dedicated class for products
class Product {
    String name;
    int stock;
    int minimum;

    public Product(String name, int stock, int minimum) {
        this.name = name;
        this.stock = stock;
        this.minimum = minimum;
    }

    //created a mathod to check thye availability inside the product class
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
        Product[] inventoryList = new Product[5]; //declared an array of product class

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter name for the product number " + i + ":");
            String name = sc.next();
            System.out.print("Enter available stock for the product: ");
            int stock = sc.nextInt();
            System.out.print("Enter minimum stock requirement for the product:");
            int minimum = sc.nextInt();
            //took the name, stock and minimum amount as saperate input
            inventoryList[i] = new Product(name, stock, minimum); //used the inputs to create an object of the product class
        }
        //used the mathod inside the product class to check availability
        for (Product p : inventoryList) {
            p.checkStock();
        }
        //closed scanner
        sc.close();
    }
}
