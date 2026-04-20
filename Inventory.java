import java.util.Scanner;
class Product {
    String pro_name;
    int pro_stock;
    int req_pro;
    Product(String name, int pro_stock, int req_pro){
        this.pro_name=name;
        this.pro_stock=pro_stock;
        this.req_pro=req_pro;
    }
    
}
public class Inventory {

    void checking_stock(String product_name,int pro_stock ,int Required_stock){
         if(pro_stock< Required_stock)
            System.out.println(product_name + " Restock Required");
        else
            System.out.println(product_name + " Stock OK");
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String product;
        int stock;
        int req_pro;

        for(int i=0;i<5;i++){
        System.out.println("Enter product name:");
        product= sc.next();
        System.out.println("Stock:");
        stock = sc.nextInt();
        System.out.println("Minimum:");
        req_pro = sc.nextInt();
        System.out.println("\nInventory Report");
        checking_stock(product,stock, req_pro);
        }

        

       
    }
} 
