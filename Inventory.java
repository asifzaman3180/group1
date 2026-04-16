import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //String p1,p2,p3,p4,p5;
        String productName1, productName2, productName3, productName4, productName5;
        //int s1,s2,s3,s4,s5;
        int stock[5];
        int minimum[5];

        System.out.println("Enter product name:");
        productName1 = sc.next();
        System.out.println("Stock:");
        stock[0] = sc.nextInt();
        System.out.println("Minimum:");
        minimum[0] = sc.nextInt();

        System.out.println("Enter product name:");
        productName2 = sc.next();
        System.out.println("Stock:");
        stock[1] = sc.nextInt();
        System.out.println("Minimum:");
        minimum[1] = sc.nextInt();

        System.out.println("Enter product name:");
        productName3 = sc.next();
        System.out.println("Stock:");
        stock[2] = sc.nextInt();
        System.out.println("Minimum:");
        minimum[2] = sc.nextInt();

        System.out.println("Enter product name:");
        productName4 = sc.next();
        System.out.println("Stock:");
        stock[3] = sc.nextInt();
        System.out.println("Minimum:");
        minimum[3] = sc.nextInt();

        System.out.println("Enter product name:");
        productName5 = sc.next();
        System.out.println("Stock:");
        stock[4] = sc.nextInt();
        System.out.println("Minimum:");
        minimum[4] = sc.nextInt();

        System.out.println("\nInventory Report");

        if(stock[0] < minimum[0])
            System.out.println(productName1 + " Restock Required");
        else
            System.out.println(productName1 + " Stock OK");

        if(stock[1] < minimum[1])
            System.out.println(productName2 + " Restock Required");
        else
            System.out.println(productName2 + " Stock OK");

        if(stock[2] < minimum[2])
            System.out.println(productName3 + " Restock Required");
        else
            System.out.println(productName3 + " Stock OK");

        if(stock[3] < minimum[3])
            System.out.println(productName4 + " Restock Required");
        else
            System.out.println(productName4 + " Stock OK");

        if(stock[4] < minimum[4])
            System.out.println(productName5 + " Restock Required");
        else
            System.out.println(productName5 + " Stock OK");

    }
}
