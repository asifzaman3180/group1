import java.util.Scanner;


public class Inventory {
    Scanner sc = new Scanner(System.in); //sc is a scan fucntion 
    String chips,speed,coco,rice,water; // these are product names,,, these are string variables
    int chips_stock,speed_stock,coco_stock,rice_stock,water_stock; // these int veriables will tell us if the product is in stock or stock out
    int chips_min,speed_min,coco_min,rice_min,water_min; // these int variables will tell us if the products are below minimum or not

    void product_info(){ // this mathod is for product informations
         System.out.println("Enter product name:"); // product 1 info
        chips = sc.next();
        System.out.println("Stock:");
        chips_stock = sc.nextInt();
        System.out.println("Minimum:");
        chips_min = sc.nextInt();

        System.out.println("Enter product name:"); //product 2 info
        speed = sc.next();
        System.out.println("Stock:");
        speed_stock = sc.nextInt();
        System.out.println("Minimum:");
        speed_min = sc.nextInt();

        System.out.println("Enter product name:"); //product 3 info
        coco = sc.next();
        System.out.println("Stock:");
        coco_stock = sc.nextInt();
        System.out.println("Minimum:");
        coco_min = sc.nextInt();

        System.out.println("Enter product name:"); //product 4 info
        rice = sc.next();
        System.out.println("Stock:");
        rice_stock = sc.nextInt();
        System.out.println("Minimum:");
        rice_min = sc.nextInt();

        System.out.println("Enter product name:"); //product 5 info
        water = sc.next();
        System.out.println("Stock:");
        water_stock = sc.nextInt();
        System.out.println("Minimum:");
        water_min = sc.nextInt();
    }
    void Inventory_Report(){ //this mathods is for inventory reports
        System.out.println("\nInventory Report");

        if(chips_stock < chips_min) //product 1
            System.out.println(chips + " Restock Required");
        else
            System.out.println(chips + " Stock OK");

        if(speed_stock < speed_min)  //product 2
            System.out.println(speed + " Restock Required");
        else
            System.out.println(speed + " Stock OK");

        if(coco_stock < coco_min) //product 3
            System.out.println(coco + " Restock Required");
        else
            System.out.println(coco + " Stock OK");

        if(rice_stock < rice_min) //product 4
            System.out.println(rice + " Restock Required");
        else
            System.out.println(rice + " Stock OK");

        if(water_stock < water_min) //product 5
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
