import java.util.Scanner;
class Inventory_report{// class for product stock report
     void stock_need(int stock,int min_stock,String product){
        if( stock < min_stock){
            System.out.println(product+" Restock Required");
        }
        else{
            System.out.println(product+" Stock Ok");
        }
     }
}
class ProductInfo{ //class for product details 
    String product;//product name 
    int stock;//current stock
    int min_stock;//minimum stock
}
public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);//object created to get input facility 
        Inventory_report report = new Inventory_report();//object created for reporting
        ProductInfo First = new ProductInfo(),Second = new ProductInfo(),Third = new ProductInfo();//object created for first product 
        ProductInfo Fourth = new ProductInfo(), Fifth = new ProductInfo(); 
        System.out.println("Enter product name:");
        First.product = sc.next();//input product name 
        System.out.println("Stock:");
        First.stock = sc.nextInt();//input current stock 
        System.out.println("Minimum:");
        First.min_stock = sc.nextInt();//input minimum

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
        report.stock_need(First.stock,First.min_stock,First.product); //Taking input of first product
        report.stock_need(Second.stock,Second.min_stock,Second.product);//Taking input of second product
        report.stock_need(Third.stock,Third.min_stock,Third.product);//Taking input of third product
        report.stock_need(Fourth.stock,Fourth.min_stock,Fourth.product);//Taking input of fourth product
        report.stock_need(Fifth.stock,Fifth.min_stock,Fifth.product);//Taking input of fifth product
    }
}
