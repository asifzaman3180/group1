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
public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Inventory_report report = new Inventory_report();
        String First_product,Second_product,Third_product,Fourth_product,Fifth_product;
        int First_stock,Second_stock,Third_stock,Fourth_stock,Fifth_stock;
        int First_min_stock,Second_min_stock,Third_min_stock,Fourth_min_stock,Fifth_min_stock;

        System.out.println("Enter product name:");
        First_product = sc.next();
        System.out.println("Stock:");
        First_stock = sc.nextInt();
        System.out.println("Minimum:");
        First_min_stock = sc.nextInt();

        System.out.println("Enter product name:");
        Second_product = sc.next();
        System.out.println("Stock:");
        Second_stock = sc.nextInt();
        System.out.println("Minimum:");
        Second_min_stock = sc.nextInt();

        System.out.println("Enter product name:");
        Third_product = sc.next();
        System.out.println("Stock:");
        Third_stock = sc.nextInt();
        System.out.println("Minimum:");
        Third_min_stock = sc.nextInt();

        System.out.println("Enter product name:");
        Fourth_product = sc.next();
        System.out.println("Stock:");
        Fourth_stock = sc.nextInt();
        System.out.println("Minimum:");
        Fourth_min_stock = sc.nextInt();

        System.out.println("Enter product name:");
        Fifth_product = sc.next();
        System.out.println("Stock:");
        Fifth_stock = sc.nextInt();
        System.out.println("Minimum:");
        Fifth_min_stock = sc.nextInt();

        System.out.println("\nInventory Report");
        report.stock_need(First_stock,First_min_stock,First_product);
        report.stock_need(Second_stock,Second_min_stock,Second_product);
        report.stock_need(Third_stock,Third_min_stock,Third_product);
        report.stock_need(Fourth_stock,Fourth_min_stock,Fourth_product);
        report.stock_need(Fifth_stock,Fifth_min_stock,Fifth_product);
    }
}
