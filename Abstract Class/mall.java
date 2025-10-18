// Write a program in java to create abstract class called mall and abstract method called product and take dynamically user input from user like item id, item price, item quantity and print total price and use proper method to display data.
import java.util.Scanner;

class main{
	public static void main(String[] args){
		// mall m;
		// cash_counter c=new cash_counter();
		// m=c;
		mall m=new cash_counter();
		m.product();
	}
}
abstract class mall{
	int id,quantity;
	double price;
	public abstract void product();
}
class cash_counter extends mall{
	public void product(){
		Scanner sc=new Scanner(System.in);
		
		System.out.print("\nEnter Item Id : ");
		id=sc.nextInt();
		
		System.out.print("Enter Item Price : ");
		price=sc.nextDouble();
		
		System.out.print("Enter Item Quantity : ");
		quantity=sc.nextInt();
		
		putdata();
	}
	public void putdata(){
		System.out.println("\nItem Id : "+id);
		System.out.println("Item Price : "+price);
		System.out.println("Item Quantity : "+quantity);
		System.out.printf("Item Total Price : %.2f",(price*quantity));
	}
}