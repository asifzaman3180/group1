import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String product1,product2,product3,product4,product5;
        int stock1,stock2,stock3,stock4,stock5;
        int min1,min2,min3,min4,min5;

        System.out.println("Enter product name:");
        product1 = sc.next();
        System.out.println("Stock:");
        stock1 = sc.nextInt();
        System.out.println("Minimum:");
        min1 = sc.nextInt();

        System.out.println("Enter product name:");
        product2 = sc.next();
        System.out.println("Stock:");
        stock2 = sc.nextInt();
        System.out.println("Minimum:");
        min2 = sc.nextInt();

        System.out.println("Enter product name:");
        product3 = sc.next();
        System.out.println("Stock:");
        stock3 = sc.nextInt();
        System.out.println("Minimum:");
        min3 = sc.nextInt();

        System.out.println("Enter product name:");
        product4 = sc.next();
        System.out.println("Stock:");
        stock4 = sc.nextInt();
        System.out.println("Minimum:");
        min4 = sc.nextInt();

        System.out.println("Enter product name:");
        product5 = sc.next();
        System.out.println("Stock:");
        stock5 = sc.nextInt();
        System.out.println("Minimum:");
        min5 = sc.nextInt();

        System.out.println("\nInventory Report");

        if(stock1 < min1)
            System.out.println(product1 + " Restock Required");
        else
            System.out.println(product1 + " Stock OK");

        if(stock2 < min2)
            System.out.println(product2 + " Restock Required");
        else
            System.out.println(product2 + " Stock OK");

        if(stock3 < min3)
            System.out.println(product3 + " Restock Required");
        else
            System.out.println(product3 + " Stock OK");

        if(stock4 < min4)
            System.out.println(product4 + " Restock Required");
        else
            System.out.println(product4 + " Stock OK");

        if(stock5 < min5)
            System.out.println(product5 + " Restock Required");
        else
            System.out.println(product5 + " Stock OK");

    }
}
