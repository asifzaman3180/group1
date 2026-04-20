 import java.util.Scanner;



 class Product{
    String product;
    int stock;
    int minimum;

    Scanner scan = new Scanner(System.in);
    void takeproductinput(){
        System.out.println("Enter product name:");
        product = scan.next();
        System.out.println("Stock:");
        stock = scan.nextInt();
        System.out.println("Minimum:");
        minimum = scan.nextInt();
    }

    void restock(){
        if(stock < minimum)
            System.out.println(product + " Restock Required");
        else
            System.out.println(product + " Stock OK");
    }
}

public class Inventory{
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        int n;
        System.out.println("Enter total number of products : ");
        n = scan.nextInt();
        for(int i=0;i<n;i++){
            Product product= new Product();
            product.takeproductinput();
            product.restock();
        }
    }
}