import java.util.Scanner;

public class Inventory {

    
    static void Input(String product[], int stock[], int min_stock[], int num)
    {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < num; i++)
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
        int num = 5;
        String[] product = new String[num];
        int[] stock = new int[num];
        int[] min_stock = new int[num];

        Input(product, stock, min_stock, num);

        System.out.println("\nInventory Report");

        for (int i = 0; i < num; i++)     // compairing stock
        {
            if(stock[i] < min_stock[i])
                System.out.println(product[i] + " Restock Needed");
            else
                System.out.println(product[i] + " Stock OK");
        }
    

        // if current stock is more then minimum limit than the company is out of danger
    }
}
