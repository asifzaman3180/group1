import java.util.Scanner;

public class Inventory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String Apple,ice_creem,mango,orange,banana;
        int Apple_stock,ice_creem_stock,mango_stock,orange_stock,banana_stock;
        int req_apple,req_ice_creem,req_mango,req_orange,req_banana;

        System.out.println("Enter product name:");
        Apple = sc.next();
        System.out.println("Stock:");
        Apple_stock = sc.nextInt();
        System.out.println("Minimum:");
        req_apple = sc.nextInt();

        System.out.println("Enter product name:");
        ice_creem = sc.next();
        System.out.println("Stock:");
        ice_creem_stock = sc.nextInt();
        System.out.println("Minimum:");
        req_ice_creem = sc.nextInt();

        System.out.println("Enter product name:");
        mango = sc.next();
        System.out.println("Stock:");
        mango_stock = sc.nextInt();
        System.out.println("Minimum:");
        req_mango = sc.nextInt();

        System.out.println("Enter product name:");
        orange = sc.next();
        System.out.println("Stock:");
        orange_stock = sc.nextInt();
        System.out.println("Minimum:");
        req_orange = sc.nextInt();

        System.out.println("Enter product name:");
        banana = sc.next();
        System.out.println("Stock:");
        banana_stock = sc.nextInt();
        System.out.println("Minimum:");
        req_banana = sc.nextInt();

        System.out.println("\nInventory Report");

        if(Apple_stock < req_apple)
            System.out.println(Apple + " Restock Required");
        else
            System.out.println(Apple + " Stock OK");

        if(ice_creem_stock < req_ice_creem)
            System.out.println(ice_creem + " Restock Required");
        else
            System.out.println(ice_creem + " Stock OK");

        if(mango_stock < req_mango)
            System.out.println(mango + " Restock Required");
        else
            System.out.println(mango + " Stock OK");

        if(orange_stock < req_orange)
            System.out.println(orange + " Restock Required");
        else
            System.out.println(orange + " Stock OK");

        if(banana_stock < req_banana)
            System.out.println(banana + " Restock Required");
        else
            System.out.println(banana + " Stock OK");

    }
} 
