import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {

        Scanner scaning = new Scanner(System.in);

        String product_1,product_2,product_3,product_4,product_5;
        int stock_1,stock_2,stock_3,stock_4,stock_5;
        int min_1,min_2,min_3,min_4,min_5;

        System.out.println("Enter product name:");
        product_1 = scaning.next();
        System.out.println("Stock:");
        stock_1 = scaning.nextInt();
        System.out.println("Minimum:");
        min_1 = scaning.nextInt();

        System.out.println("Enter product name:");
        product_2 = scaning.next();
        System.out.println("Stock:");
        stock_2 = scaning.nextInt();
        System.out.println("Minimum:");
        min_2 = scaning.nextInt();

        System.out.println("Enter product name:");
        product_3 = scaning.next();
        System.out.println("Stock:");
        stock_3 = scaning.nextInt();
        System.out.println("Minimum:");
        min_3 = scaning.nextInt();

        System.out.println("Enter product name:");
        product_4 = scaning.next();
        System.out.println("Stock:");
        stock_4 = scaning.nextInt();
        System.out.println("Minimum:");
        min_4 = scaning.nextInt();

        System.out.println("Enter product name:");
        product_5 = scaning.next();
        System.out.println("Stock:");
        stock_5 = scaning.nextInt();
        System.out.println("Minimum:");
        min_5 = scaning.nextInt();

        System.out.println("\nInventory Report");

        if(stock_1 < min_1)
            System.out.println(product_1 + " Restock Required");
        else
            System.out.println(product_1 + " Stock OK");

        if(stock_2 < min_2)
            System.out.println(product_2 + " Restock Required");
        else
            System.out.println(product_2 + " Stock OK");

        if(stock_3 < min_3)
            System.out.println(product_3 + " Restock Required");
        else
            System.out.println(product_3 + " Stock OK");

        if(stock_4 < min_4)
            System.out.println(product_4 + " Restock Required");
        else
            System.out.println(product_4 + " Stock OK");

        if(stock_5 < min_5)
            System.out.println(product_5 + " Restock Required");
        else
            System.out.println(product_5 + " Stock OK");

    }
}
