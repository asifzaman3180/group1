 import java.util.Scanner;


//product class
 class Product{
    //product details
    String product;
    int stock;
    int minimum;

    Scanner scan = new Scanner(System.in);
    //taking inputs
    void takeproductinput(){
        System.out.println("Enter product name:");
        product = scan.next();
        System.out.println("Stock:");
        stock = scan.nextInt();
        System.out.println("Minimum:");
        minimum = scan.nextInt();
    }
    //check for stock 
    void restock(){
        if(stock < minimum)
            System.out.println(product + " Restock Required");
        else
            System.out.println(product + " Stock OK");
    }
}

// main class
public class Inventory{
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        //scan for number of inputs
        int n;
        System.out.println("Enter total number of products : ");
        n = scan.nextInt();

        // scan the inputs and do the rest work
        for(int i=0;i<n;i++){
            Product product= new Product();
            product.takeproductinput();
            product.restock();
        }
    }
}