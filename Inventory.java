import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String product1,product2,product3,product4,product5;
        int stock1,stock2,stock3,stock4,stock5;
        int minimumStock1,minimumStock2,minimumStock3,minimumStock4,minimumStock5;

        System.out.println("Enter product name:");
        product1 = sc.next();
        System.out.println("Stock:");
        stock1 = sc.nextInt();
        System.out.println("Minimum:");
        minimumStock1 = sc.nextInt();

        System.out.println("Enter product name:");
        product2 = sc.next();
        System.out.println("Stock:");
        stock2 = sc.nextInt();
        System.out.println("Minimum:");
        minimumStock2 = sc.nextInt();

        System.out.println("Enter product name:");
        product3 = sc.next();
        System.out.println("Stock:");
        stock3 = sc.nextInt();
        System.out.println("Minimum:");
        minimumStock3 = sc.nextInt();

        System.out.println("Enter product name:");
        product4 = sc.next();
        System.out.println("Stock:");
        stock4 = sc.nextInt();
        System.out.println("Minimum:");
        minimumStock4 = sc.nextInt();

        System.out.println("Enter product name:");
        product5 = sc.next();
        System.out.println("Stock:");
        stock5 = sc.nextInt();
        System.out.println("Minimum:");
        minimumStock5 = sc.nextInt();

        System.out.println("\nInventory Report");

        if(stock1 < minimumStock1)
            System.out.println(product1 + " Restock Required");
        else
            System.out.println(product1 + " Stock OK");

        if(stock2 < minimumStock2)
            System.out.println(product2 + " Restock Required");
        else
            System.out.println(product2 + " Stock OK");

        if(stock3 < minimumStock3)
            System.out.println(product3 + " Restock Required");
        else
            System.out.println(product3 + " Stock OK");

        if(stock4 < minimumStock4)
            System.out.println(product4 + " Restock Required");
        else
            System.out.println(product4 + " Stock OK");

        if(stock5 < minimumStock5)
            System.out.println(product5 + " Restock Required");
        else
            System.out.println(product5 + " Stock OK");

    }
}
