import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many product you want to enter: ");
        int n;
        n = sc.nextInt();
        String product_name = null;
        int stock_value = 0;
        int min_value = 0; 
        for(int i = 0; i < n; i++){
            System.out.println("Enter product name:");
            product_name = sc.next();
            System.out.println("Stock:");
            stock_value = sc.nextInt();
            System.out.println("Minimum:");
            min_value = sc.nextInt();  
        }
        System.out.println("Inventory Port:");
        for(int j = 0; j < n; j++){
            if(stock_value < min_value)
            System.out.println(product_name + " Restock Required");
            else
            System.out.println(product_name + " Stock OK");
        }
        
    }
        
}
