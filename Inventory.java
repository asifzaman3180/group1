import java.util.Scanner;
class Product_Information{ //class creation for product information and generating report
    String product_name;//variable declearation
    int stock_value;
    int min_value; 
    public void product(){  //Taking product information 
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter product name:");
        product_name = sc.next();
        System.out.println("Stock:");
        stock_value = sc.nextInt();
        System.out.println("Minimum:");
        min_value = sc.nextInt();  
    }

    public void report(){  //generate report
        if (stock_value < min_value)
            System.out.println(product_name + " Restock Required");
        else
            System.out.println(product_name + " Stock OK");
    }
}
public class Inventory {

    public static void main(String[] args) {
        System.out.println("How many product you want to enter: ");
        Scanner sc = new Scanner(System.in); //creating object for taking input
        Product_Information pr = new Product_Information(); //creating object for run method
        int n; n = sc.nextInt();
            for(int i = 0; i < n; i++){
                pr.product(); //function calling for taking product information
            }
            System.out.println("Inventory Port:");
            for (int j = 0; j < n; j++){
                pr.report(); //function calling for showing report
            }
    }
}
