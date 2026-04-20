import java.util.Scanner;

public class Inventory {

    
    static void Input(String product[], int stock[], int min_stock[])
    {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 5; i++)
        {
            System.out.println("Enter product name:");
            product[i] = sc.next();
            System.out.println("Stock:");
            stock[i] = sc.nextInt();
            System.out.println("Minimum:");
            min_stock[i] = sc.nextInt();
        }
    }

    public static void main(String[] args) 
    {
        String[] product = new String[5];
        int[] stock = new int[5];
        int[] min_stock = new int[5];

        System.out.println("\nInventory Report");

        for (int i = 0; i < 5; i++)     // compairing stock
        {
            if(stock[i] < min_stock[i])
                System.out.println(product[i] + " Restock Needed");
            else
                System.out.println(product[i] + " Stock OK");
        }
    

        // if current stock is more then minimum limit than the company is out of danger
    }
}
