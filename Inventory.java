import java.util.Scanner;

class Product{
    String name;
    int stock;
    int minimumStock;
    static void stockStatus(String product,int stock, int minimumStock){
    if(stock < minimumStock)
        System.out.println(product + " Restock Required");
    else
        System.out.println(product + " Stock OK");
    }
}

public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;
        n = sc.nextInt();

        while(n > 0){
            Product product = new Product(); 
            System.out.println("Enter product name:");
            product.name = sc.next();

            System.out.println("Stock:");
            product.stock = sc.nextInt();

            System.out.println("Minimum:");
            product.minimumStock = sc.nextInt();

            product.stockStatus(product.name, product.stock, product.minimumStock);
            n--;
        }
    }
}
