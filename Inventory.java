import java.util.Scanner;

class Product{

        String p[] = new String[100];
        int s[] = new int[100];
        int m[] = new int[100];

}

public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Product product = new Product();
       

        System.out.println("Enter product name:");
        product.p[1] = sc.next();
        System.out.println("Stock:");
        product.s[1] = sc.nextInt();
        System.out.println("Minimum:");
        product.m[1] = sc.nextInt();

        System.out.println("Enter product name:");
        product.p[2] = sc.next();
        System.out.println("Stock:");
        product.s[2] = sc.nextInt();
        System.out.println("Minimum:");
        product.m[2] = sc.nextInt();

        System.out.println("Enter product name:");
        product.p[3] = sc.next();
        System.out.println("Stock:");
        product.s[3] = sc.nextInt();
        System.out.println("Minimum:");
        product.m[3] = sc.nextInt();

        System.out.println("Enter product name:");
        product.p[4] = sc.next();
        System.out.println("Stock:");
        product.s[4] = sc.nextInt();
        System.out.println("Minimum:");
        product.m[4] = sc.nextInt();

        System.out.println("Enter product name:");
        product.p[5] = sc.next();
        System.out.println("Stock:");
        product.s[5] = sc.nextInt();
        System.out.println("Minimum:");
        product.m[5] = sc.nextInt();

        System.out.println("\nInventory Report");

        if(product.s[1] < product.m[1])
            System.out.println(product.p[1] + " Restock Required");
        else
            System.out.println(product.p[1] + " Stock OK");

        if(product.s[2] < product.m[2])
            System.out.println(product.p[2] + " Restock Required");
        else
            System.out.println(product.p[2] + " Stock OK");

        if(product.s[3] < product.m[3])
            System.out.println(product.p[3] + " Restock Required");
        else
            System.out.println(product.p[3] + " Stock OK");

        if(product.s[4] < product.m[4])
            System.out.println(product.p[4] + " Restock Required");
        else
            System.out.println(product.p[4] + " Stock OK");

        if(product.s[5] < product.m[5])
            System.out.println(product.p[5] + " Restock Required");
        else
            System.out.println(product.p[5] + " Stock OK");

    }
}
