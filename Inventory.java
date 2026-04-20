import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] product = new String[5];
        int[] stock = new int[5];
        int[] min_stock = new int[5];

        for (int i = 0; i < 5; i++)     // taking input
        {
            System.out.println("Enter product name:");
            product[i] = sc.next();
            System.out.println("Stock:");
            stock[i] = sc.nextInt();
            System.out.println("Minimum:");
            min_stock[i] = sc.nextInt();
        }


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
