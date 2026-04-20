import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String product1,product2,product3,product4,product5;
        int stock_of_product1,stock_of_product2,stock_of_product3,stock_of_product4,stock_of_product5;
        int minimum_amount_needed_for_product1,minimum_amount_needed_for_product2,minimum_amount_needed_for_product3,minimum_amount_needed_for_product4,minimum_amount_needed_for_product5;

        System.out.println("Enter product name:");
        product1 = sc.next();
        System.out.println("Stock:");
        stock_of_product1 = sc.nextInt();
        System.out.println("Minimum:");
        minimum_amount_needed_for_product1 = sc.nextInt();

        System.out.println("Enter product name:");
        product2 = sc.next();
        System.out.println("Stock:");
        stock_of_product2 = sc.nextInt();
        System.out.println("Minimum:");
        minimum_amount_needed_for_product2 = sc.nextInt();

        System.out.println("Enter product name:");
        product3 = sc.next();
        System.out.println("Stock:");
        stock_of_product3 = sc.nextInt();
        System.out.println("Minimum:");
        minimum_amount_needed_for_product3 = sc.nextInt();

        System.out.println("Enter product name:");
        product4 = sc.next();
        System.out.println("Stock:");
        stock_of_product4 = sc.nextInt();
        System.out.println("Minimum:");
        minimum_amount_needed_for_product4 = sc.nextInt();

        System.out.println("Enter product name:");
        product5 = sc.next();
        System.out.println("Stock:");
        stock_of_product5 = sc.nextInt();
        System.out.println("Minimum:");
        minimum_amount_needed_for_product5 = sc.nextInt();

        System.out.println("\nInventory Report");

        if(stock_of_product1 < minimum_amount_needed_for_product1)
            System.out.println(product1 + " Restock Required");
        else
            System.out.println(product1 + " Stock OK");

        if(stock_of_product2 < minimum_amount_needed_for_product2)
            System.out.println(product2 + " Restock Required");
        else
            System.out.println(product2 + " Stock OK");

        if(stock_of_product3 < minimum_amount_needed_for_product3)
            System.out.println(product3 + " Restock Required");
        else
            System.out.println(product3 + " Stock OK");

        if(stock_of_product4 < minimum_amount_needed_for_product4)
            System.out.println(product4 + " Restock Required");
        else
            System.out.println(product4 + " Stock OK");

        if(stock_of_product5 < minimum_amount_needed_for_product5)
            System.out.println(product5 + " Restock Required");
        else
            System.out.println(product5 + " Stock OK");

    }
}
