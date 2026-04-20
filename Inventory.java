import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String product1, product2, product3, product4, product5;
        int stock1, stock2, stock3, stock4, stock5;
        int minimum1, minimum2, minimum3, minimum4, minimum5;

        System.out.println("Enter product name:");
        product1 = scan.next();
        System.out.println("Stock:");
        stock1 = scan.nextInt();
        System.out.println("Minimum:");
        minimum1 = scan.nextInt();

        System.out.println("Enter product name:");
        product2 = scan.next();
        System.out.println("Stock:");
        stock2 = scan.nextInt();
        System.out.println("Minimum:");
        minimum2 = scan.nextInt();

        System.out.println("Enter product name:");
        product3 = scan.next();
        System.out.println("Stock:");
        stock3 = scan.nextInt();
        System.out.println("Minimum:");
        minimum3 = scan.nextInt();

        System.out.println("Enter product name:");
        product4 = scan.next();
        System.out.println("Stock:");
        stock4 = scan.nextInt();
        System.out.println("Minimum:");
        minimum4 = scan.nextInt();

        System.out.println("Enter product name:");
        product5 = scan.next();
        System.out.println("Stock:");
        stock5 = scan.nextInt();
        System.out.println("Minimum:");
        minimum5 = scan.nextInt();

        System.out.println("\nInventory Report");

        if (stock1 < minimum1)
            System.out.println(product1 + " Restock Required");
        else
            System.out.println(product1 + " Stock OK");

        if (stock2 < minimum2)
            System.out.println(product2 + " Restock Required");
        else
            System.out.println(product2 + " Stock OK");

        if (stock3 < minimum3)
            System.out.println(product3 + " Restock Required");
        else
            System.out.println(product3 + " Stock OK");

        if (stock4 < minimum4)
            System.out.println(product4 + " Restock Required");
        else
            System.out.println(product4 + " Stock OK");

        if (stock5 < minimum5)
            System.out.println(product5 + " Restock Required");
        else
            System.out.println(product5 + " Stock OK");

    }
}
