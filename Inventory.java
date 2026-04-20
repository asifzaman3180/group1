import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] p = new String[5];
        int[] s = new int[5];
        int[] m = new int[5];

        System.out.println("Enter product name:");
        p1 = sc.next();
        System.out.println("Stock:");
        s1 = sc.nextInt();
        System.out.println("Minimum:");
        m1 = sc.nextInt();

        System.out.println("Enter product name:");
        p2 = sc.next();
        System.out.println("Stock:");
        s2 = sc.nextInt();
        System.out.println("Minimum:");
        m2 = sc.nextInt();

        System.out.println("Enter product name:");
        p3 = sc.next();
        System.out.println("Stock:");
        s3 = sc.nextInt();
        System.out.println("Minimum:");
        m3 = sc.nextInt();

        System.out.println("Enter product name:");
        p4 = sc.next();
        System.out.println("Stock:");
        s4 = sc.nextInt();
        System.out.println("Minimum:");
        m4 = sc.nextInt();

        System.out.println("Enter product name:");
        p5 = sc.next();
        System.out.println("Stock:");
        s5 = sc.nextInt();
        System.out.println("Minimum:");
        m5 = sc.nextInt();

        System.out.println("\nInventory Report");

        if(s1 < m1)
            System.out.println(p1 + " Restock Required");
        else
            System.out.println(p1 + " Stock OK");

        if(s2 < m2)
            System.out.println(p2 + " Restock Required");
        else
            System.out.println(p2 + " Stock OK");

        if(s3 < m3)
            System.out.println(p3 + " Restock Required");
        else
            System.out.println(p3 + " Stock OK");

        if(s4 < m4)
            System.out.println(p4 + " Restock Required");
        else
            System.out.println(p4 + " Stock OK");

        if(s5 < m5)
            System.out.println(p5 + " Restock Required");
        else
            System.out.println(p5 + " Stock OK");

    }
}
