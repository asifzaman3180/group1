import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String Name_Of_product1,Name_Of_product2,Name_Of_product3,Name_Of_product4,Name_Of_product5;
        int stock_Of_product1,stock_Of_product2,stock_Of_product3,stock_Of_product4,stock_Of_product5;
        int minimumStock_Of_product1,minimumStock_Of_product2,minimumStock_Of_product3,minimumStock_Of_product4,minimumStock_Of_product5;

        System.out.println("Enter product name:");
        Name_Of_product1 = scanner.next();
        System.out.println("Stock:");
        stock_Of_product1 = scanner.nextInt();
        System.out.println("Minimum:");
        minimumStock_Of_product1 = scanner.nextInt();

        System.out.println("Enter product name:");
        Name_Of_product2 = scanner.next();
        System.out.println("Stock:");
        stock_Of_product2 = scanner.nextInt();
        System.out.println("Minimum:");
        minimumStock_Of_product2 = scanner.nextInt();

        System.out.println("Enter product name:");
        Name_Of_product3 = scanner.next();
        System.out.println("Stock:");
        stock_Of_product3 = scanner.nextInt();
        System.out.println("Minimum:");
        minimumStock_Of_product3 = scanner.nextInt();

        System.out.println("Enter product name:");
        Name_Of_product4 = scanner.next();
        System.out.println("Stock:");
        stock_Of_product4 = scanner.nextInt();
        System.out.println("Minimum:");
        minimumStock_Of_product4 = scanner.nextInt();

        System.out.println("Enter product name:");
        Name_Of_product5 = scanner.next();
        System.out.println("Stock:");
        stock_Of_product5 = scanner.nextInt();
        System.out.println("Minimum:");
        minimumStock_Of_product5 = scanner.nextInt();

        System.out.println("\nInventory Report");

        if(stock_Of_product1 < minimumStock_Of_product1)
            System.out.println(Name_Of_product1 + " Restock Required");
        else
            System.out.println(Name_Of_product1 + " Stock OK");

        if(stock_Of_product2 < minimumStock_Of_product2)
            System.out.println(Name_Of_product2 + " Restock Required");
        else
            System.out.println(Name_Of_product2 + " Stock OK");

        if(stock_Of_product3 < minimumStock_Of_product3)
            System.out.println(Name_Of_product3 + " Restock Required");
        else
            System.out.println(Name_Of_product3 + " Stock OK");

        if(stock_Of_product4 < minimumStock_Of_product4)
            System.out.println(Name_Of_product4 + " Restock Required");
        else
            System.out.println(Name_Of_product4 + " Stock OK");

        if(stock_Of_product5 < minimumStock_Of_product5)
            System.out.println(Name_Of_product5 + " Restock Required");
        else
            System.out.println(Name_Of_product5 + " Stock OK");

    }      
}
