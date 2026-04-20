import java.util.Scanner;

public class Inventory {

    public static void input_taking_dicission(){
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

        System.out.println("\nInventory Report");

        if(stock < minimum)
            System.out.println(product + " Restock Required");
        else
            System.out.println(product + " Stock OK");
    }


    public static void main(String[] args) {
        input_taking_dicission();
        input_taking_dicission();
        input_taking_dicission();
        input_taking_dicission();
        input_taking_dicission();
        Inventory object= new Inventory();
      
    }


}
