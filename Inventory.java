import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] p = new String[5];
        int[] s = new int[5];
        int[] m = new int[5];

        for (int i = 0; i < 5; i++)     // taking input
        {
            System.out.println("Enter product name:");
            p[i] = sc.next();
            System.out.println("Stock:");
            s[i] = sc.nextInt();
            System.out.println("Minimum:");
            m[i] = sc.nextInt();
        }


        System.out.println("\nInventory Report");


        for (int i = 0; i < 5; i++)     // compairing stock
        {
            if(s[i] < m[i])
                System.out.println(p[i] + " Restock Needed");
            else
                System.out.println(p[i] + " Stock OK");
        }
    

        // if current stock is more then minimum limit than the company is out of danger
    }
}
