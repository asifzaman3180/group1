import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String p[] = new String[100];
        int s[] = new int[100];
        int m[] = new int[100];

        System.out.println("Enter product name:");
        p[1] = sc.next();
        System.out.println("Stock:");
        s[1] = sc.nextInt();
        System.out.println("Minimum:");
        m[1] = sc.nextInt();

        System.out.println("Enter product name:");
        p[2] = sc.next();
        System.out.println("Stock:");
        s[2] = sc.nextInt();
        System.out.println("Minimum:");
        m[2] = sc.nextInt();

        System.out.println("Enter product name:");
        p[3] = sc.next();
        System.out.println("Stock:");
        s[3] = sc.nextInt();
        System.out.println("Minimum:");
        m[3] = sc.nextInt();

        System.out.println("Enter product name:");
        p[4] = sc.next();
        System.out.println("Stock:");
        s[4] = sc.nextInt();
        System.out.println("Minimum:");
        m[4] = sc.nextInt();

        System.out.println("Enter product name:");
        p[5] = sc.next();
        System.out.println("Stock:");
        s[5] = sc.nextInt();
        System.out.println("Minimum:");
        m[5] = sc.nextInt();

        System.out.println("\nInventory Report");

        if(s[1] < m[1])
            System.out.println(p[1] + " Restock Required");
        else
            System.out.println(p[1] + " Stock OK");

        if(s[2] < m[2])
            System.out.println(p[2] + " Restock Required");
        else
            System.out.println(p[2] + " Stock OK");

        if(s[3] < m[3])
            System.out.println(p[3] + " Restock Required");
        else
            System.out.println(p[3] + " Stock OK");

        if(s[4] < m[4])
            System.out.println(p[4] + " Restock Required");
        else
            System.out.println(p[4] + " Stock OK");

        if(s[5] < m[5])
            System.out.println(p[5] + " Restock Required");
        else
            System.out.println(p[5] + " Stock OK");

    }
}
