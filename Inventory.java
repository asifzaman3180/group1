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

        //declaring new product
        Product product = new Product();

        //declaring arrays for products name, stock and minimum stock
        String[] productName = new String[quantity];
        int[] productStock = new int[quantity];
        int[] productMinimumStock = new int[quantity];
        for(int i = 0; i < quantity; i++){
            //taking product name input
            System.out.println("Enter product name:");
            productName[i] = sc.next();
            

            //taking input for product stock
            System.out.println("Stock:");
            productStock[i] = sc.nextInt();

            //taking input for minimum stock
            System.out.println("Minimum:");
            productMinimumStock[i] = sc.nextInt();

            //Printing if the product's stock is ok or needed.
            product.stockStatus(productName[i], productStock[i], productMinimumStock[i]);
        }
    }
}
