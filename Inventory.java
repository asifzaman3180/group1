import java.util.Scanner;

public class Inventory {
    String product;
	int stock;
	int min;
	//OOP structure
    Inventory(string product, int stock, int min){
        this.product=product;
        this.stock=stock;
        this.min=min;
    }
    //module
    void Restock(string product, int stock,int min){
        int inventory=new Inventory(product,stock,min);

	    if(stock<min)
		    System.out.println(product + " Restock Required");
	    else
		    System.out.println(product + " Stock OK");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String product[];
        int stock[];
        int min[];


       
	for(int i=0;i<4;i++){
        System.out.println("Enter product name:");
        product[] = sc.next();
        System.out.println("Stock:");
        stock[] = sc.nextInt();
        System.out.println("Minimum:");
        min[] = sc.nextInt();
	}
   

        Restock(product1,stock1,min1);
        Restock(product2,stock2,min2);
        Restock(product3,stock3,min3);
        Restock(product4,stock4,min4);
        Restock(product5,stock5,min5);
        
        

        
    }
}
