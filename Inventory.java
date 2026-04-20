import java.util.Scanner;

//Creating new class
class Product{
    String name;
    int stock;
    int minimumStock;

    //this method checks if the product stock if more than the minimum stock required
    static void stockStatus(String product,int stock, int minimumStock){
    if(stock < minimumStock)
        System.out.println(product + " Restock Required");
    else
        System.out.println(product + " Stock OK");
    }
}

public class Inventory {

    public static void main(String[] args) {
        // Scanner for taking input
        Scanner sc = new Scanner(System.in);

        //Number of products
        System.out.println("Enter product quantity:");
        int quantity;
        quantity = sc.nextInt();

        while(quantity > 0){
            //declaring class name product
            Product product = new Product(); 

            //Taking input for product name
            System.out.println("Enter product name:");
            product.name = sc.next();

            //taking input for product stock
            System.out.println("Stock:");
            product.stock = sc.nextInt();

            //taking input for minimum stock
            System.out.println("Minimum:");
            product.minimumStock = sc.nextInt();

            //Printing if the product's stock is ok or needed.
            product.stockStatus(product.name, product.stock, product.minimumStock);

            //after every query decreasing the remaining queary or quantity or number of products
            quantity--;
        }
    }
}
