import java.util.Scanner;

class Product{

        String product_name[] = new String[100];
        int stock[] = new int[100];
        int minimum[] = new int[100];

        public void is_enough(String product_name,int stock_val,int minimum_val){
          if(stock_val < minimum_val)
            System.out.println(product_name + " Restock Required");
        else
            System.out.println(product_name + " Stock OK");  
        }

}

public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Product product = new Product();
       


        for(int i=0;i<5;i++){ 

        System.out.println("Enter product name:");
        product.product_name[i] = sc.next();
        System.out.println("Stock:");
        product.stock[i] = sc.nextInt();
        System.out.println("Minimum:");
        product.minimum[i] = sc.nextInt();

        }
/*
        System.out.println("Enter product name:");
        product.product_name[2] = sc.next();
        System.out.println("Stock:");
        product.stock[2] = sc.nextInt();
        System.out.println("Minimum:");
        product.minimum[2] = sc.nextInt();

        System.out.println("Enter product name:");
        product.product_name[3] = sc.next();
        System.out.println("Stock:");
        product.stock[3] = sc.nextInt();
        System.out.println("Minimum:");
        product.minimum[3] = sc.nextInt();

        System.out.println("Enter product name:");
        product.product_name[4] = sc.next();
        System.out.println("Stock:");
        product.stock[4] = sc.nextInt();
        System.out.println("Minimum:");
        product.minimum[4] = sc.nextInt();

        System.out.println("Enter product name:");
        product.product_name[5] = sc.next();
        System.out.println("Stock:");
        product.stock[5] = sc.nextInt();
        System.out.println("Minimum:");
        product.minimum[5] = sc.nextInt();
*/
        System.out.println("\nInventory Report");

        for(int i=0;i<5;i++){ 

            product.is_enough(product.product_name[i],product.stock[i],product.minimum[i]);
        }
/*
        if(product.stock[2] < product.minimum[2])
            System.out.println(product.product_name[2] + " Restock Required");
        else
            System.out.println(product.product_name[2] + " Stock OK");

        if(product.stock[3] < product.minimum[3])
            System.out.println(product.product_name[3] + " Restock Required");
        else
            System.out.println(product.product_name[3] + " Stock OK");

        if(product.stock[4] < product.minimum[4])
            System.out.println(product.product_name[4] + " Restock Required");
        else
            System.out.println(product.product_name[4] + " Stock OK");

        if(product.stock[5] < product.minimum[5])
            System.out.println(product.product_name[5] + " Restock Required");
        else
            System.out.println(product.product_name[5] + " Stock OK");
*/
    }
}
