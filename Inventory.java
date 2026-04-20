import java.util.Scanner;

public class Inventory {

    public static void input_taking_dicission(){     ///Here method is created for inserting product name, current stock and minimum stock limit.
        String product;
        int stock;
        int minimum;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter product name:");
        product = sc.next();
        System.out.println("Stock:");
        stock = sc.nextInt();
        System.out.println("Minimum:");
        minimum = sc.nextInt();

        System.out.println("\nInventory Report");               // Here inventory report is shown
        if(stock < minimum)                                        // if current stock is less then the minimum required stock 
                System.out.println(product + " Restock Required");  // then we have to restock our stock and if current stock is greater 
        else                                                         // we don't need to restock.
            System.out.println(product + " Stock OK");
    }


    public static void main(String[] args) {
        input_taking_dicission();                       //Calling the method for taking input and giving the report of stock.
        input_taking_dicission();
        input_taking_dicission();
        input_taking_dicission();
        input_taking_dicission();
        Inventory object= new Inventory();              // Creating an object of the Inventory class.
      
    }


}
