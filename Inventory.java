import java.util.Scanner;
//product function
class Product{
        int max;
        
        Product(int max_overload){
          
           max=max_overload;
           

        }

        // can not use max String[max]
        String product_name[] = new String[100];
        int stock[] = new int[100];
        int minimum[] = new int[100];
        
        //  shows if stock is enough or not

        public void is_enough(String product_name,int stock_val,int minimum_val){
          if(stock_val < minimum_val)
            System.out.println(product_name + " Restock Required");
        else
            System.out.println(product_name + " Stock OK");  
        }

}
// main function
public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int max_product;
        System.out.println("Enter Max product :");
        max_product = sc.nextInt();
        // constructor 
        Product product = new Product(max_product);
       

       // input 
        for(int i=0;i<max_product;i++){ 

        System.out.println("Enter product name:");
        product.product_name[i] = sc.next();
        System.out.println("Stock:");
        product.stock[i] = sc.nextInt();
        System.out.println("Minimum:");
        product.minimum[i] = sc.nextInt();

        }
        


        // output
        System.out.println("\nInventory Report");

        for(int i=0;i<max_product;i++){ 

            product.is_enough(product.product_name[i],product.stock[i],product.minimum[i]);
        }

    }
}
