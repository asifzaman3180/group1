import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String First_product,Second_product,Third_product,Fourth_product,Fifth_product;
        int First_stock,Second_stock,Third_stock,Fourth_stock,Fifth_stock;
        int First_min_stock,Second_min_stock,Third_min_stock,Fourth_min_stock,Fifth_min_stock;

        System.out.println("Enter product name:");
        First_product = sc.next();
        System.out.println("Stock:");
        First_stock = sc.nextInt();
        System.out.println("Minimum:");
        First_min_stock = sc.nextInt();

        System.out.println("Enter product name:");
        Second_product = sc.next();
        System.out.println("Stock:");
        Second_stock = sc.nextInt();
        System.out.println("Minimum:");
        Second_min_stock = sc.nextInt();

        System.out.println("Enter product name:");
        Third_product = sc.next();
        System.out.println("Stock:");
        Third_stock = sc.nextInt();
        System.out.println("Minimum:");
        Third_min_stock = sc.nextInt();

        System.out.println("Enter product name:");
        Fourth_product = sc.next();
        System.out.println("Stock:");
        Fourth_stock = sc.nextInt();
        System.out.println("Minimum:");
        Fourth_min_stock = sc.nextInt();

        System.out.println("Enter product name:");
        Fifth_product = sc.next();
        System.out.println("Stock:");
        Fifth_stock = sc.nextInt();
        System.out.println("Minimum:");
        Fifth_min_stock = sc.nextInt();

        System.out.println("\nInventory Report");

        if(First_stock < First_min_stock)
            System.out.println(First_product + " Restock Required");
        else
            System.out.println(First_product + " Stock OK");

        if(Second_stock < Second_min_stock)
            System.out.println(Second_product + " Restock Required");
        else
            System.out.println(Second_product + " Stock OK");

        if(Third_stock < Third_min_stock)
            System.out.println(Third_product + " Restock Required");
        else
            System.out.println(Third_product + " Stock OK");

        if(Fourth_stock < Fourth_min_stock)
            System.out.println(Fourth_product + " Restock Required");
        else
            System.out.println(Fourth_product + " Stock OK");

        if(Fifth_stock < Fifth_min_stock)
            System.out.println(Fifth_product + " Restock Required");
        else
            System.out.println(Fifth_product + " Stock OK");

    }
}
