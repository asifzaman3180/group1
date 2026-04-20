import java.util.Scanner;


public class Inventory {
    static void stockStatus(String product,int stock, int minimumStock){
    if(stock < minimumStock)
        System.out.println(product + " Restock Required");
    else
        System.out.println(product + " Stock OK");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;
        n = sc.nextInt();

        while(n > 0){
            String product;
            System.out.println("Enter product name:");
            product = sc.next();

            int stock;
            System.out.println("Stock:");
            stock = sc.nextInt();

            int minimumStock;
            System.out.println("Minimum:");
            minimumStock = sc.nextInt();

            stockStatus(product,stock,minimumStock);
            n--;
        }
    }
}
