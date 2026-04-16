import java.util.Scanner;

class Product{
    String productName;
    int stock, minimum;
    public void Report(String productN, int stockN, int minimumN){
        this.productName = productN;
        this.stock = stockN;
        this.minimum = minimumN;
        if(stock < minimum)
            System.out.println(productName + " Restock Required");
        else
            System.out.println(productName + " Stock OK");
    }
}

public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //String p1,p2,p3,p4,p5;
        int numofProdct = 5;
        String productName;
        //int s1,s2,s3,s4,s5;
        
        int stock;
        int minimum;
        //OOP Structure
        Product object = new Product();

        System.out.println("\nInventory Report");

        for(int i=0;i<numofProdct;i++){
            System.out.println("Enter product name:");
            productName = sc.next();
            System.out.println("Stock:");
            stock = sc.nextInt();
            System.out.println("Minimum:");
            minimum = sc.nextInt();

            object.Report(productName,stock,minimum);
        }
 

    }
}
