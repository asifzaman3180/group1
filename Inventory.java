import java.util.Scanner;
class Inventory_report{
     void stock_need(int stock,int min_stock,String product){
        if( stock < min_stock){
            System.out.println(product+" Restock Required");
        }
        else{
            System.out.println(product+" Stock Ok");
        }
     }
}
class ProductInfo{
    String product;
    int stock;
    int min_stock;
}
public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Inventory_report report = new Inventory_report();
        ProductInfo First = new ProductInfo(),Second = new ProductInfo(),Third = new ProductInfo();
        ProductInfo Fourth = new ProductInfo(), Fifth = new ProductInfo(); 
        System.out.println("Enter product name:");
        First.product = sc.next();
        System.out.println("Stock:");
        First.stock = sc.nextInt();
        System.out.println("Minimum:");
        First.min_stock = sc.nextInt();

        System.out.println("Enter product name:");
        Second.product = sc.next();
        System.out.println("Stock:");
        Second.stock = sc.nextInt();
        System.out.println("Minimum:");
        Second.min_stock = sc.nextInt();

        System.out.println("Enter product name:");
        Third.product = sc.next();
        System.out.println("Stock:");
        Third.stock = sc.nextInt();
        System.out.println("Minimum:");
        Third.min_stock = sc.nextInt();

        System.out.println("Enter product name:");
        Fourth.product = sc.next();
        System.out.println("Stock:");
        Fourth.stock = sc.nextInt();
        System.out.println("Minimum:");
        Fourth.min_stock = sc.nextInt();

        System.out.println("Enter product name:");
        Fifth.product = sc.next();
        System.out.println("Stock:");
        Fifth.stock = sc.nextInt();
        System.out.println("Minimum:");
        Fifth.min_stock = sc.nextInt();

        System.out.println("\nInventory Report");
        report.stock_need(First.stock,First.min_stock,First.product);
        report.stock_need(Second.stock,Second.min_stock,Second.product);
        report.stock_need(Third.stock,Third.min_stock,Third.product);
        report.stock_need(Fourth.stock,Fourth.min_stock,Fourth.product);
        report.stock_need(Fifth.stock,Fifth.min_stock,Fifth.product);
    }
}
