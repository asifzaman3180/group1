import java.util.Scanner; //import file 

public class Student { //Class declaration
    Student() {
        System.out.println("Hi"); //Constructor calling
    }
}

public class Inventory { //given Class

    public static void main(String[] args) { //main function

        Scanner scanner = new Scanner(System.in);

        String price1,price2,price3,price4,price5; //Input
        int sell1,sell2,sell3,sell4,sell5;
        int minimu1,minnimum2,minimum3,minimum4,minimum5;

        System.out.println("Enter product name:"); //output
        price1 = scanner.next();
        System.out.println("Stock: ");
        sell1 = sc.nextInt();
        System.out.println("Minimum: ");
        minimum1 = scanner.nextInt();

        System.out.println("Enter product name:");
        price2 = scanner.next();
        System.out.println("Stock:");
        sell2 = scanner.nextInt();
        System.out.println("Minimum:");
        minimum2 = scanner.nextInt();

        System.out.println("Enter product name:");
        price3 = scanner.next();
        System.out.println("Stock:");
        sell3 = scanner.nextInt();
        System.out.println("Minimum:");
        minimum3 = scanner.nextInt();

        System.out.println("Enter product name:");
        price4 = scanner.next();
        System.out.println("Stock:" );
        sell4 = scanner.nextInt();
        System.out.println("Minimum:" );
        minimum4 = scanner.nextInt();

        System.out.println("Enter product name: ");
        price5 = scanner.next();
        System.out.println("Stock: " );
        sell5 = scanner.nextInt();
        System.out.println("Minimum :" );
        minimum5 = scanner.nextInt();

        System.out.println("\nInventory Report "  ); //Condition && Decision making

        if(s1 < m1)
            System.out.println(price1 + " Restock Required" ); //If condition is true
        else
            System.out.println(price1 + " Stock OK"); //if condition is false

        if(sell2 < minimum2)
            System.out.println(price2 + " Restock Required ");
        else
            System.out.println(price2 + " Stock OK ");

        if(sell3 < minimum3)
            System.out.println(price3 + " Restock Required "); //compare sell and minimum
        else
            System.out.println(price3 + " Stock OK ");

        if(sell4 < minimum4)
            System.out.println(price4 + " Restock Required ");
        else
            System.out.println(price4 + " Stock OK ");

        if(sell5 < minimum5)
            System.out.println(price5 + " Restock Required  ");
        else
            System.out.println(price5 + " Stock OK "); //SUMMARY REPORT

    }
}
