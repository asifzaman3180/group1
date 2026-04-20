import java.util.Scanner;

public class Inventory {
    Scanner sc = new Scanner(System.in);
    String chips,speed,coco,rice,water;
    int chips_stock,speed_stock,coco_stock,rice_stock,water_stock;
    int chips_min,speed_min,coco_min,rice_min,water_min;

    void product_info(){
         System.out.println("Enter product name:");
        chips = sc.next();
        System.out.println("Stock:");
        chips_stock = sc.nextInt();
        System.out.println("Minimum:");
        chips_min = sc.nextInt();

        System.out.println("Enter product name:");
        speed = sc.next();
        System.out.println("Stock:");
        speed_stock = sc.nextInt();
        System.out.println("Minimum:");
        speed_min = sc.nextInt();

        System.out.println("Enter product name:");
        coco = sc.next();
        System.out.println("Stock:");
        coco_stock = sc.nextInt();
        System.out.println("Minimum:");
        coco_min = sc.nextInt();

        System.out.println("Enter product name:");
        rice = sc.next();
        System.out.println("Stock:");
        rice_stock = sc.nextInt();
        System.out.println("Minimum:");
        rice_min = sc.nextInt();

        System.out.println("Enter product name:");
        water = sc.next();
        System.out.println("Stock:");
        water_stock = sc.nextInt();
        System.out.println("Minimum:");
        water_min = sc.nextInt();
    }
    void Inventory_Report(){
        System.out.println("\nInventory Report");

        if(chips_stock < chips_min)
            System.out.println(chips + " Restock Required");
        else
            System.out.println(chips + " Stock OK");

        if(speed_stock < speed_min)
            System.out.println(speed + " Restock Required");
        else
            System.out.println(speed + " Stock OK");

        if(coco_stock < coco_min)
            System.out.println(coco + " Restock Required");
        else
            System.out.println(coco + " Stock OK");

        if(rice_stock < rice_min)
            System.out.println(rice + " Restock Required");
        else
            System.out.println(rice + " Stock OK");

        if(water_stock < water_min)
            System.out.println(water + " Restock Required");
        else
            System.out.println(water + " Stock OK");
    }

    public static void main(String[] args) {
        
        Inventory newInvo =new Inventory();
        newInvo.product_info();
        newInvo.Inventory_Report();
    }
}
